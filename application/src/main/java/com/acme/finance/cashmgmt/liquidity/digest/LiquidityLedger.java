package com.acme.finance.cashmgmt.liquidity.digest;

import com.acme.finance.kit.text.Text;

/** The record of a liquidity ledger and its current status. */
public final class LiquidityLedger {
    private final String code;
    private final String title;
    private int createdAt;
    private final int graceDays;
    private final double ceiling;
    private double budget;
    private final int tenorDays;
    private final int batchSize;
    private String costCenter;
    private String checksum;
    private LiquidityLedgerStatus status;

    public LiquidityLedger(
            String code,
            String title,
            int createdAt,
            int graceDays,
            double ceiling,
            double budget,
            int tenorDays,
            int batchSize,
            String costCenter,
            String checksum,
            LiquidityLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.createdAt = createdAt;
        this.graceDays = graceDays;
        this.ceiling = ceiling;
        this.budget = budget;
        this.tenorDays = tenorDays;
        this.batchSize = batchSize;
        this.costCenter = costCenter;
        this.checksum = checksum;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public double getCeiling() {
        return ceiling;
    }

    public double getBudget() {
        return budget;
    }

    public void setBudget(double budget) {
        this.budget = budget;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public void setCostCenter(String costCenter) {
        this.costCenter = costCenter;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public LiquidityLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityLedgerStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case WITHDRAWN -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(LiquidityLedgerStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == LiquidityLedgerStatus.REJECTED || next == LiquidityLedgerStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(LiquidityLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedTotal() {
        return Math.round((double) graceDays * (double) batchSize * 100.0) / 100.0;
    }

    public LiquidityLedger copy() {
        return new LiquidityLedger(
                code,
                title,
                createdAt,
                graceDays,
                ceiling,
                budget,
                tenorDays,
                batchSize,
                costCenter,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
