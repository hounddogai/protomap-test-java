package com.acme.finance.leasing.rightofuse.tier;

import com.acme.finance.kit.text.Text;

/** A right of use slot. Its code is unique within a tenant. */
public final class RightOfUseSlot {
    private String code;
    private String name;
    private int batchSize;
    private double cost;
    private final double margin;
    private String summary;
    private double interestRate;
    private RightOfUseSlotStatus status;

    public RightOfUseSlot(
            String code,
            String name,
            int batchSize,
            double cost,
            double margin,
            String summary,
            double interestRate,
            RightOfUseSlotStatus status) {
        this.code = code;
        this.name = name;
        this.batchSize = batchSize;
        this.cost = cost;
        this.margin = margin;
        this.summary = summary;
        this.interestRate = interestRate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public void setBatchSize(int batchSize) {
        this.batchSize = batchSize;
    }

    public double getCost() {
        return cost;
    }

    public void setCost(double cost) {
        this.cost = cost;
    }

    public double getMargin() {
        return margin;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public RightOfUseSlotStatus getStatus() {
        return status;
    }

    public void setStatus(RightOfUseSlotStatus status) {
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

    public boolean canMoveTo(RightOfUseSlotStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                return next == RightOfUseSlotStatus.RESOLVED || next == RightOfUseSlotStatus.REOPENED;
            }
            case RESOLVED -> {
                return next == RightOfUseSlotStatus.REOPENED;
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

    public void moveTo(RightOfUseSlotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("right of use slot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double adjustedVolume() {
        return Math.round(((double) batchSize - cost) * 100.0) / 100.0;
    }

    public RightOfUseSlot copy() {
        return new RightOfUseSlot(code, name, batchSize, cost, margin, summary, interestRate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
