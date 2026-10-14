package com.acme.finance.taxops.nexus.metric;

import com.acme.finance.kit.text.Text;

/** A nexus reservation. Its code is unique within a tenant. */
public final class NexusReservation {
    private String code;
    private String label;
    private int createdAt;
    private String unit;
    private final String locale;
    private final String region;
    private final int retries;
    private final double threshold;
    private final String channel;
    private final int updatedAt;
    private final double cost;
    private NexusReservationStatus status;

    public NexusReservation(
            String code,
            String label,
            int createdAt,
            String unit,
            String locale,
            String region,
            int retries,
            double threshold,
            String channel,
            int updatedAt,
            double cost,
            NexusReservationStatus status) {
        this.code = code;
        this.label = label;
        this.createdAt = createdAt;
        this.unit = unit;
        this.locale = locale;
        this.region = region;
        this.retries = retries;
        this.threshold = threshold;
        this.channel = channel;
        this.updatedAt = updatedAt;
        this.cost = cost;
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

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getLocale() {
        return locale;
    }

    public String getRegion() {
        return region;
    }

    public int getRetries() {
        return retries;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getChannel() {
        return channel;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public double getCost() {
        return cost;
    }

    public NexusReservationStatus getStatus() {
        return status;
    }

    public void setStatus(NexusReservationStatus status) {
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

    public boolean canMoveTo(NexusReservationStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == NexusReservationStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(NexusReservationStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus reservation %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "nexus reservation", code);
    }

    public double effectiveTotal() {
        return Math.round((double) createdAt * (double) updatedAt * 100.0) / 100.0;
    }

    public NexusReservation copy() {
        return new NexusReservation(
                code,
                label,
                createdAt,
                unit,
                locale,
                region,
                retries,
                threshold,
                channel,
                updatedAt,
                cost,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
