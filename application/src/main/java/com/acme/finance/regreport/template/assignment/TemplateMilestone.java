package com.acme.finance.regreport.template.assignment;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A template milestone. Its code is unique within a tenant. */
public final class TemplateMilestone {
    private final String code;
    private final String title;
    private final int retries;
    private final double ceiling;
    private final Map<String, String> attributes;
    private final String timezone;
    private int createdAt;
    private final double maximum;
    private final int graceDays;
    private final String checksum;
    private final int limit;
    private TemplateMilestoneStatus status;

    public TemplateMilestone(
            String code,
            String title,
            int retries,
            double ceiling,
            Map<String, String> attributes,
            String timezone,
            int createdAt,
            double maximum,
            int graceDays,
            String checksum,
            int limit,
            TemplateMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.retries = retries;
        this.ceiling = ceiling;
        this.attributes = attributes;
        this.timezone = timezone;
        this.createdAt = createdAt;
        this.maximum = maximum;
        this.graceDays = graceDays;
        this.checksum = checksum;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getRetries() {
        return retries;
    }

    public double getCeiling() {
        return ceiling;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getTimezone() {
        return timezone;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public double getMaximum() {
        return maximum;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getChecksum() {
        return checksum;
    }

    public int getLimit() {
        return limit;
    }

    public TemplateMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(TemplateMilestoneStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(TemplateMilestoneStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == TemplateMilestoneStatus.IN_PROGRESS || next == TemplateMilestoneStatus.CANCELLED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == TemplateMilestoneStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(TemplateMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("template milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double adjustedTotal() {
        return Math.round((double) graceDays * (double) createdAt * 100.0) / 100.0;
    }

    public TemplateMilestone copy() {
        return new TemplateMilestone(
                code,
                title,
                retries,
                ceiling,
                attributes,
                timezone,
                createdAt,
                maximum,
                graceDays,
                checksum,
                limit,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
