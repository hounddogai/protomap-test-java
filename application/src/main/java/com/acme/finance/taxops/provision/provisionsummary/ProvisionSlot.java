package com.acme.finance.taxops.provision.provisionsummary;

import com.acme.finance.kit.text.Text;

/** A provision slot. Its code is unique within a tenant. */
public final class ProvisionSlot {
    private final String code;
    private final String label;
    private final String timezone;
    private final String counterparty;
    private int startsAt;
    private final boolean visible;
    private final double weight;
    private ProvisionSlotStatus status;

    public ProvisionSlot(
            String code,
            String label,
            String timezone,
            String counterparty,
            int startsAt,
            boolean visible,
            double weight,
            ProvisionSlotStatus status) {
        this.code = code;
        this.label = label;
        this.timezone = timezone;
        this.counterparty = counterparty;
        this.startsAt = startsAt;
        this.visible = visible;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getTimezone() {
        return timezone;
    }

    public String getCounterparty() {
        return counterparty;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public boolean isVisible() {
        return visible;
    }

    public double getWeight() {
        return weight;
    }

    public ProvisionSlotStatus getStatus() {
        return status;
    }

    public void setStatus(ProvisionSlotStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ProvisionSlotStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == ProvisionSlotStatus.ARCHIVED;
            }
            case RESOLVED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ProvisionSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("provision slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "provision slot", code);
    }

    public double netLoad() {
        return Math.round((double) startsAt * weight * 100.0) / 100.0;
    }

    public ProvisionSlot copy() {
        return new ProvisionSlot(code, label, timezone, counterparty, startsAt, visible, weight, status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
