package com.acme.finance.leasing.lease.preference;

import com.acme.finance.kit.text.Text;

/** One lease slot, with what the planners need to act on it. */
public final class LeaseSlot {
    private final String code;
    private final String label;
    private final boolean pinned;
    private int updatedAt;
    private final double discount;
    private final String region;
    private String channel;
    private final String unit;
    private final double principal;
    private int revision;
    private LeaseSlotStatus status;

    public LeaseSlot(
            String code,
            String label,
            boolean pinned,
            int updatedAt,
            double discount,
            String region,
            String channel,
            String unit,
            double principal,
            int revision,
            LeaseSlotStatus status) {
        this.code = code;
        this.label = label;
        this.pinned = pinned;
        this.updatedAt = updatedAt;
        this.discount = discount;
        this.region = region;
        this.channel = channel;
        this.unit = unit;
        this.principal = principal;
        this.revision = revision;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public boolean isPinned() {
        return pinned;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getDiscount() {
        return discount;
    }

    public String getRegion() {
        return region;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public String getUnit() {
        return unit;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public LeaseSlotStatus getStatus() {
        return status;
    }

    public void setStatus(LeaseSlotStatus status) {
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

    public boolean canMoveTo(LeaseSlotStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case REVOKED -> {
                return next == LeaseSlotStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LeaseSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lease slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedValue() {
        return Math.round(((double) updatedAt - discount) * 100.0) / 100.0;
    }

    public LeaseSlot copy() {
        return new LeaseSlot(
                code,
                label,
                pinned,
                updatedAt,
                discount,
                region,
                channel,
                unit,
                principal,
                revision,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
