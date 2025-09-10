package dev.yeunikey.models;

import java.util.List;
import java.util.UUID;

public class Report {

    private UUID uniqueId;
    private long senderId;

    private String title;
    private List<String> content;

    @Override
    public String toString() {
        return "Report{" +
                "uniqueId=" + uniqueId +
                ", senderId=" + senderId +
                ", title='" + title + '\'' +
                ", content=" + String.join(", ", content) +
                '}';
    }

    private Report (Report.Builder builder) {
        this.uniqueId = UUID.randomUUID();
        this.senderId = builder.senderId;
        this.title = builder.title;
        this.content = builder.content;
    }

    public UUID getUniqueId() {
        return uniqueId;
    }

    public long getSenderId() {
        return senderId;
    }

    public String getTitle() {
        return title;
    }

    public List<String> getContent() {
        return content;
    }

    public static class Builder {

        private long senderId;

        private String title;
        private List<String> content;

        public Builder senderId(long senderId) {
            this.senderId = senderId;
            return this;
        }

        public Builder title(String title) {
            this.title = title;
            return this;
        }

        public Builder content(List<String> content) {
            this.content = content;
            return this;
        }

        public Report build() {
            return new Report(this);
        }

    }

}
