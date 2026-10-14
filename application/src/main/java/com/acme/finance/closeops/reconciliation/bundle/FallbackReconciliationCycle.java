package com.acme.finance.closeops.reconciliation.bundle;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a fallback reconciliation cycle and its current status. */
public final class FallbackReconciliationCycle {
    private final String code;
    private final String name;
    private final double threshold;
    private final Map<String, String> attributes;
    private final String summary;
    private final double maximum;
    private final String notes;
    private FallbackReconciliationCycleStatus status;

    public FallbackReconciliationCycle(
            String code,
            String name,
            double threshold,
            Map<String, String> attributes,
            String summary,
            double maximum,
            String notes,
            FallbackReconciliationCycleStatus status) {
        this.code = code;
        this.name = name;
        this.threshold = threshold;
        this.attributes = attributes;
        this.summary = summary;
        this.maximum = maximum;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getThreshold() {
        return threshold;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getSummary() {
        return summary;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getNotes() {
        return notes;
    }

    public FallbackReconciliationCycleStatus getStatus() {
        return status;
    }

    public void setStatus(FallbackReconciliationCycleStatus status) {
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

    public boolean canMoveTo(FallbackReconciliationCycleStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == FallbackReconciliationCycleStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == FallbackReconciliationCycleStatus.COMPLETED || next == FallbackReconciliationCycleStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == FallbackReconciliationCycleStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FallbackReconciliationCycleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fallback reconciliation cycle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "fallback reconciliation cycle", code);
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

    public double adjustedVolume() {
        return Math.round(threshold * maximum * 100.0) / 100.0;
    }

    public FallbackReconciliationCycle copy() {
        return new FallbackReconciliationCycle(code, name, threshold, attributes, summary, maximum, notes, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
