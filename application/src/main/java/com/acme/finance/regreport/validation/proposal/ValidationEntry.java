package com.acme.finance.regreport.validation.proposal;

import com.acme.finance.kit.text.Text;

/** The record of a validation entry and its current status. */
public final class ValidationEntry {
    private final String code;
    private String label;
    private final double exposure;
    private int updatedAt;
    private final String source;
    private String channel;
    private final double cost;
    private final boolean approved;
    private ValidationEntryStatus status;

    public ValidationEntry(
            String code,
            String label,
            double exposure,
            int updatedAt,
            String source,
            String channel,
            double cost,
            boolean approved,
            ValidationEntryStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.updatedAt = updatedAt;
        this.source = source;
        this.channel = channel;
        this.cost = cost;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public double getExposure() {
        return exposure;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getSource() {
        return source;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public double getCost() {
        return cost;
    }

    public boolean isApproved() {
        return approved;
    }

    public ValidationEntryStatus getStatus() {
        return status;
    }

    public void setStatus(ValidationEntryStatus status) {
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

    public boolean canMoveTo(ValidationEntryStatus next) {
        switch (status) {
            case DRAFT -> {
                switch (next) {
                    case SUSPENDED -> {
                        return true;
                    }
                }
                return false;
            }
            case PENDING -> {
                return next == ValidationEntryStatus.ACTIVE;
            }
            case ACTIVE -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ValidationEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("validation entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double projectedVolume() {
        return Math.round(((double) updatedAt + cost) * 100.0) / 100.0;
    }

    public ValidationEntry copy() {
        return new ValidationEntry(code, label, exposure, updatedAt, source, channel, cost, approved, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
