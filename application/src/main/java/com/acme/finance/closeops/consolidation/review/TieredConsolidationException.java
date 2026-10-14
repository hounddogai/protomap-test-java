package com.acme.finance.closeops.consolidation.review;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A tiered consolidation exception. Its code is unique within a tenant. */
public final class TieredConsolidationException {
    private final String code;
    private final String label;
    private final String channel;
    private final String notes;
    private final int limit;
    private final String summary;
    private final Map<String, String> attributes;
    private final int graceDays;
    private final String locale;
    private TieredConsolidationExceptionStatus status;

    public TieredConsolidationException(
            String code,
            String label,
            String channel,
            String notes,
            int limit,
            String summary,
            Map<String, String> attributes,
            int graceDays,
            String locale,
            TieredConsolidationExceptionStatus status) {
        this.code = code;
        this.label = label;
        this.channel = channel;
        this.notes = notes;
        this.limit = limit;
        this.summary = summary;
        this.attributes = attributes;
        this.graceDays = graceDays;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getChannel() {
        return channel;
    }

    public String getNotes() {
        return notes;
    }

    public int getLimit() {
        return limit;
    }

    public String getSummary() {
        return summary;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getLocale() {
        return locale;
    }

    public TieredConsolidationExceptionStatus getStatus() {
        return status;
    }

    public void setStatus(TieredConsolidationExceptionStatus status) {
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

    public boolean canMoveTo(TieredConsolidationExceptionStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == TieredConsolidationExceptionStatus.CANCELLED;
            }
            case SCHEDULED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == TieredConsolidationExceptionStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(TieredConsolidationExceptionStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered consolidation exception %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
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

    public double weightedVolume() {
        return Math.round((double) graceDays * (double) limit * 100.0) / 100.0;
    }

    public TieredConsolidationException copy() {
        return new TieredConsolidationException(
                code,
                label,
                channel,
                notes,
                limit,
                summary,
                attributes,
                graceDays,
                locale,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
