package com.acme.finance.investor.commitment.mapping;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A commitment quota. Its code is unique within a tenant. */
public final class CommitmentQuota {
    private final String code;
    private final String label;
    private final int valueDate;
    private final String notes;
    private double threshold;
    private final String title;
    private final double budget;
    private final Map<String, String> attributes;
    private final String timezone;
    private final String source;
    private final boolean visible;
    private CommitmentQuotaStatus status;

    public CommitmentQuota(
            String code,
            String label,
            int valueDate,
            String notes,
            double threshold,
            String title,
            double budget,
            Map<String, String> attributes,
            String timezone,
            String source,
            boolean visible,
            CommitmentQuotaStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.notes = notes;
        this.threshold = threshold;
        this.title = title;
        this.budget = budget;
        this.attributes = attributes;
        this.timezone = timezone;
        this.source = source;
        this.visible = visible;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getNotes() {
        return notes;
    }

    public double getThreshold() {
        return threshold;
    }

    public void setThreshold(double threshold) {
        this.threshold = threshold;
    }

    public String getTitle() {
        return title;
    }

    public double getBudget() {
        return budget;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getSource() {
        return source;
    }

    public boolean isVisible() {
        return visible;
    }

    public CommitmentQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(CommitmentQuotaStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case EXPIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CommitmentQuotaStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == CommitmentQuotaStatus.REVOKED || next == CommitmentQuotaStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == CommitmentQuotaStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(CommitmentQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("commitment quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "commitment quota", code);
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
        return Math.round(budget * threshold * 100.0) / 100.0;
    }

    public CommitmentQuota copy() {
        return new CommitmentQuota(
                code,
                label,
                valueDate,
                notes,
                threshold,
                title,
                budget,
                attributes,
                timezone,
                source,
                visible,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
