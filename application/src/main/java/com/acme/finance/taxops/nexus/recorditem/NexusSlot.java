package com.acme.finance.taxops.nexus.recorditem;

import com.acme.finance.kit.text.Text;

/** The record of a nexus slot and its current status. */
public final class NexusSlot {
    private String code;
    private final String title;
    private double rate;
    private int endsAt;
    private final String source;
    private final String region;
    private int updatedAt;
    private NexusSlotStatus status;

    public NexusSlot(
            String code,
            String title,
            double rate,
            int endsAt,
            String source,
            String region,
            int updatedAt,
            NexusSlotStatus status) {
        this.code = code;
        this.title = title;
        this.rate = rate;
        this.endsAt = endsAt;
        this.source = source;
        this.region = region;
        this.updatedAt = updatedAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getTitle() {
        return title;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getSource() {
        return source;
    }

    public String getRegion() {
        return region;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public NexusSlotStatus getStatus() {
        return status;
    }

    public void setStatus(NexusSlotStatus status) {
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

    public boolean canMoveTo(NexusSlotStatus next) {
        switch (status) {
            case CREATED -> {
                return next == NexusSlotStatus.VALIDATED;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(NexusSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("nexus slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "nexus slot", code);
    }

    public double projectedVolume() {
        return Math.round((rate + (double) updatedAt) * 100.0) / 100.0;
    }

    public NexusSlot copy() {
        return new NexusSlot(code, title, rate, endsAt, source, region, updatedAt, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
