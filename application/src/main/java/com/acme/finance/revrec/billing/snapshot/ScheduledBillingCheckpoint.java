package com.acme.finance.revrec.billing.snapshot;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** One scheduled billing checkpoint, with what the planners need to act on it. */
public final class ScheduledBillingCheckpoint {
    private final String code;
    private final String label;
    private String segment;
    private final List<String> tags;
    private int limit;
    private int expiresAt;
    private final String locale;
    private final String summary;
    private final boolean pinned;
    private final String category;
    private final int retries;
    private ScheduledBillingCheckpointStatus status;

    public ScheduledBillingCheckpoint(
            String code,
            String label,
            String segment,
            List<String> tags,
            int limit,
            int expiresAt,
            String locale,
            String summary,
            boolean pinned,
            String category,
            int retries,
            ScheduledBillingCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.segment = segment;
        this.tags = tags;
        this.limit = limit;
        this.expiresAt = expiresAt;
        this.locale = locale;
        this.summary = summary;
        this.pinned = pinned;
        this.category = category;
        this.retries = retries;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getSegment() {
        return segment;
    }

    public void setSegment(String segment) {
        this.segment = segment;
    }

    public List<String> getTags() {
        return tags;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public String getLocale() {
        return locale;
    }

    public String getSummary() {
        return summary;
    }

    public boolean isPinned() {
        return pinned;
    }

    public String getCategory() {
        return category;
    }

    public int getRetries() {
        return retries;
    }

    public ScheduledBillingCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(ScheduledBillingCheckpointStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ScheduledBillingCheckpointStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == ScheduledBillingCheckpointStatus.RUNNING;
            }
            case RUNNING -> {
                return next == ScheduledBillingCheckpointStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ScheduledBillingCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("scheduled billing checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "scheduled billing checkpoint", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double effectiveExposure() {
        return Math.round((double) expiresAt * (double) limit * 100.0) / 100.0;
    }

    public ScheduledBillingCheckpoint copy() {
        return new ScheduledBillingCheckpoint(
                code,
                label,
                segment,
                tags,
                limit,
                expiresAt,
                locale,
                summary,
                pinned,
                category,
                retries,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
