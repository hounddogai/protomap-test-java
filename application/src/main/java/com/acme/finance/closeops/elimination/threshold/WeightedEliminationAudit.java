package com.acme.finance.closeops.elimination.threshold;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** One weighted elimination audit, with what the planners need to act on it. */
public final class WeightedEliminationAudit {
    private final String code;
    private final String label;
    private final String notes;
    private final String source;
    private final String name;
    private final String reviewer;
    private final int graceDays;
    private final Map<String, String> attributes;
    private WeightedEliminationAuditStatus status;

    public WeightedEliminationAudit(
            String code,
            String label,
            String notes,
            String source,
            String name,
            String reviewer,
            int graceDays,
            Map<String, String> attributes,
            WeightedEliminationAuditStatus status) {
        this.code = code;
        this.label = label;
        this.notes = notes;
        this.source = source;
        this.name = name;
        this.reviewer = reviewer;
        this.graceDays = graceDays;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getNotes() {
        return notes;
    }

    public String getSource() {
        return source;
    }

    public String getName() {
        return name;
    }

    public String getReviewer() {
        return reviewer;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public WeightedEliminationAuditStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedEliminationAuditStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(WeightedEliminationAuditStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                switch (next) {
                    case ACTIVE, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == WeightedEliminationAuditStatus.CLOSED;
            }
            case SUSPENDED -> {
                return next == WeightedEliminationAuditStatus.CLOSED;
            }
        }
        return false;
    }

    public void moveTo(WeightedEliminationAuditStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted elimination audit %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "weighted elimination audit", code);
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

    public double measuredValue() {
        return (double) graceDays;
    }

    public WeightedEliminationAudit copy() {
        return new WeightedEliminationAudit(code, label, notes, source, name, reviewer, graceDays, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
