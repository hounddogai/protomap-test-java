package com.acme.finance.closeops.consolidation.digest;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One consolidation entry, with what the planners need to act on it. */
public final class ConsolidationEntry {
    private final String code;
    private final String title;
    private final double threshold;
    private final int priority;
    private final double interestRate;
    private final String label;
    private final String entityCode;
    private final int batchSize;
    private final Map<String, String> attributes;
    private ConsolidationEntryStatus status;

    public ConsolidationEntry(
            String code,
            String title,
            double threshold,
            int priority,
            double interestRate,
            String label,
            String entityCode,
            int batchSize,
            Map<String, String> attributes,
            ConsolidationEntryStatus status) {
        this.code = code;
        this.title = title;
        this.threshold = threshold;
        this.priority = priority;
        this.interestRate = interestRate;
        this.label = label;
        this.entityCode = entityCode;
        this.batchSize = batchSize;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getThreshold() {
        return threshold;
    }

    public int getPriority() {
        return priority;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getLabel() {
        return label;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public ConsolidationEntryStatus getStatus() {
        return status;
    }

    public void setStatus(ConsolidationEntryStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ConsolidationEntryStatus next) {
        switch (status) {
            case IDLE -> {
                return next == ConsolidationEntryStatus.WARMING || next == ConsolidationEntryStatus.DRAINING;
            }
            case WARMING -> {
                return next == ConsolidationEntryStatus.DRAINING;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == ConsolidationEntryStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(ConsolidationEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("consolidation entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "consolidation entry", code);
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

    public double projectedTotal() {
        return Math.round((double) priority * threshold * 100.0) / 100.0;
    }

    public ConsolidationEntry copy() {
        return new ConsolidationEntry(
                code,
                title,
                threshold,
                priority,
                interestRate,
                label,
                entityCode,
                batchSize,
                attributes,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
