package com.acme.finance.leasing.rightofuse.exception;

import com.acme.finance.kit.text.Text;

/** A lenient right of use slot as the right of use team keeps it. */
public final class LenientRightOfUseSlot {
    private final String code;
    private String title;
    private double ceiling;
    private final String channel;
    private final String currency;
    private final int batchSize;
    private final String phone;
    private int version;
    private final String name;
    private final double budget;
    private final int sequence;
    private LenientRightOfUseSlotStatus status;

    public LenientRightOfUseSlot(
            String code,
            String title,
            double ceiling,
            String channel,
            String currency,
            int batchSize,
            String phone,
            int version,
            String name,
            double budget,
            int sequence,
            LenientRightOfUseSlotStatus status) {
        this.code = code;
        this.title = title;
        this.ceiling = ceiling;
        this.channel = channel;
        this.currency = currency;
        this.batchSize = batchSize;
        this.phone = phone;
        this.version = version;
        this.name = name;
        this.budget = budget;
        this.sequence = sequence;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getChannel() {
        return channel;
    }

    public String getCurrency() {
        return currency;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getPhone() {
        return phone;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public String getName() {
        return name;
    }

    public double getBudget() {
        return budget;
    }

    public int getSequence() {
        return sequence;
    }

    public LenientRightOfUseSlotStatus getStatus() {
        return status;
    }

    public void setStatus(LenientRightOfUseSlotStatus status) {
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

    public boolean canMoveTo(LenientRightOfUseSlotStatus next) {
        switch (status) {
            case IDLE -> {
                return next == LenientRightOfUseSlotStatus.DRAINING;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                return next == LenientRightOfUseSlotStatus.DRAINING || next == LenientRightOfUseSlotStatus.STOPPED;
            }
            case DRAINING -> {
                return next == LenientRightOfUseSlotStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(LenientRightOfUseSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("lenient right of use slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double weightedValue() {
        return Math.round(((double) batchSize - ceiling) * 100.0) / 100.0;
    }

    public LenientRightOfUseSlot copy() {
        return new LenientRightOfUseSlot(
                code,
                title,
                ceiling,
                channel,
                currency,
                batchSize,
                phone,
                version,
                name,
                budget,
                sequence,
                status);
    }

    public String groupKey() {
        return Text.normalize(channel);
    }
}
