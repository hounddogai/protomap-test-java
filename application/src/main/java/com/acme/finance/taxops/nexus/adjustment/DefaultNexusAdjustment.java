package com.acme.finance.taxops.nexus.adjustment;

import com.acme.finance.kit.text.Text;

/** A default nexus adjustment. Its code is unique within a tenant. */
public final class DefaultNexusAdjustment {
    private final String code;
    private String name;
    private String unit;
    private int updatedAt;
    private final int expiresAt;
    private String channel;
    private DefaultNexusAdjustmentStatus status;

    public DefaultNexusAdjustment(
            String code,
            String name,
            String unit,
            int updatedAt,
            int expiresAt,
            String channel,
            DefaultNexusAdjustmentStatus status) {
        this.code = code;
        this.name = name;
        this.unit = unit;
        this.updatedAt = updatedAt;
        this.expiresAt = expiresAt;
        this.channel = channel;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public String getChannel() {
        return channel;
    }

    public void setChannel(String channel) {
        this.channel = channel;
    }

    public DefaultNexusAdjustmentStatus getStatus() {
        return status;
    }

    public void setStatus(DefaultNexusAdjustmentStatus status) {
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

    public boolean canMoveTo(DefaultNexusAdjustmentStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == DefaultNexusAdjustmentStatus.EXPIRED;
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
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DefaultNexusAdjustmentStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("default nexus adjustment %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "default nexus adjustment", code);
    }

    public double weightedVolume() {
        return Math.round((double) expiresAt * (double) updatedAt * 100.0) / 100.0;
    }

    public DefaultNexusAdjustment copy() {
        return new DefaultNexusAdjustment(code, name, unit, updatedAt, expiresAt, channel, status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
