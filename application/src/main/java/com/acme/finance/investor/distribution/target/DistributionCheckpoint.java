package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** The record of a distribution checkpoint and its current status. */
public final class DistributionCheckpoint {
    private final String code;
    private final String label;
    private final double score;
    private final double amount;
    private final Map<String, String> attributes;
    private DistributionCheckpointStatus status;

    public DistributionCheckpoint(
            String code,
            String label,
            double score,
            double amount,
            Map<String, String> attributes,
            DistributionCheckpointStatus status) {
        this.code = code;
        this.label = label;
        this.score = score;
        this.amount = amount;
        this.attributes = attributes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public double getScore() {
        return score;
    }

    public double getAmount() {
        return amount;
    }

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public DistributionCheckpointStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionCheckpointStatus status) {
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

    public boolean canMoveTo(DistributionCheckpointStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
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
                return next == DistributionCheckpointStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(DistributionCheckpointStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution checkpoint %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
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

    public double effectiveLoad() {
        return Math.round((amount + score) * 100.0) / 100.0;
    }

    public DistributionCheckpoint copy() {
        return new DistributionCheckpoint(code, label, score, amount, attributes, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
