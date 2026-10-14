package com.acme.finance.revrec.schedule.summary;

import com.acme.finance.kit.text.Text;

/** A schedule metric as the schedule team keeps it. */
public final class ScheduleMetric {
    private final String code;
    private String title;
    private int revision;
    private int limit;
    private final String summary;
    private int endsAt;
    private String category;
    private final String phone;
    private final int windowDays;
    private ScheduleMetricStatus status;

    public ScheduleMetric(
            String code,
            String title,
            int revision,
            int limit,
            String summary,
            int endsAt,
            String category,
            String phone,
            int windowDays,
            ScheduleMetricStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.limit = limit;
        this.summary = summary;
        this.endsAt = endsAt;
        this.category = category;
        this.phone = phone;
        this.windowDays = windowDays;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getSummary() {
        return summary;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getCategory() {
        return category;
    }

    public void setCategory(String category) {
        this.category = category;
    }

    public String getPhone() {
        return phone;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public ScheduleMetricStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduleMetricStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduleMetricStatus next) {
        switch (status) {
            case CREATED -> {
                return next == ScheduleMetricStatus.RETIRED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == ScheduleMetricStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(ScheduleMetricStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("schedule metric %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double adjustedVolume() {
        return Math.round(((double) limit + (double) endsAt) * 100.0) / 100.0;
    }

    public ScheduleMetric copy() {
        return new ScheduleMetric(code, title, revision, limit, summary, endsAt, category, phone, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
