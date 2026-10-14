package com.acme.finance.closeops.reconciliation.rule;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A seasonal reconciliation override as the reconciliation team keeps it. */
public final class SeasonalReconciliationOverride {
    private String code;
    private String label;
    private final boolean archived;
    private int startsAt;
    private final String summary;
    private final Map<String, String> attributes;
    private SeasonalReconciliationOverrideStatus status;

    public SeasonalReconciliationOverride(
            String code,
            String label,
            boolean archived,
            int startsAt,
            String summary,
            Map<String, String> attributes,
            SeasonalReconciliationOverrideStatus status) {
        this.code = code;
        this.label = label;
        this.archived = archived;
        this.startsAt = startsAt;
        this.summary = summary;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isArchived() {
        return archived;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getSummary() {
        return summary;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public SeasonalReconciliationOverrideStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalReconciliationOverrideStatus status) {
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

    public boolean canMoveTo(SeasonalReconciliationOverrideStatus next) {
        switch (status) {
            case IDLE -> {
                return next == SeasonalReconciliationOverrideStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == SeasonalReconciliationOverrideStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(SeasonalReconciliationOverrideStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal reconciliation override %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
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

    public double measuredValue() {
        return (double) startsAt;
    }

    public SeasonalReconciliationOverride copy() {
        return new SeasonalReconciliationOverride(code, label, archived, startsAt, summary, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
