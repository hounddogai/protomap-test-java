package com.acme.finance.cashmgmt.liquidity.milestone;

import com.acme.finance.kit.text.Text;

/** A liquidity milestone as the liquidity team keeps it. */
public final class LiquidityMilestone {
    private final String code;
    private String title;
    private String locale;
    private final String category;
    private int updatedAt;
    private double rate;
    private final double amount;
    private final double ceiling;
    private final int batchSize;
    private final String phone;
    private LiquidityMilestoneStatus status;

    public LiquidityMilestone(
            String code,
            String title,
            String locale,
            String category,
            int updatedAt,
            double rate,
            double amount,
            double ceiling,
            int batchSize,
            String phone,
            LiquidityMilestoneStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.category = category;
        this.updatedAt = updatedAt;
        this.rate = rate;
        this.amount = amount;
        this.ceiling = ceiling;
        this.batchSize = batchSize;
        this.phone = phone;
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

    public String getLocale() {
        return locale;
    }

    public void setLocale(String locale) {
        this.locale = locale;
    }

    public String getCategory() {
        return category;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public double getAmount() {
        return amount;
    }

    public double getCeiling() {
        return ceiling;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public String getPhone() {
        return phone;
    }

    public LiquidityMilestoneStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityMilestoneStatus status) {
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

    public boolean canMoveTo(LiquidityMilestoneStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LiquidityMilestoneStatus.REVOKED || next == LiquidityMilestoneStatus.EXPIRED;
            }
            case GRANTED -> {
                return next == LiquidityMilestoneStatus.REVOKED;
            }
            case REVOKED -> {
                return next == LiquidityMilestoneStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityMilestoneStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity milestone %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedLoad() {
        return Math.round((ceiling - amount) * 100.0) / 100.0;
    }

    public LiquidityMilestone copy() {
        return new LiquidityMilestone(
                code,
                title,
                locale,
                category,
                updatedAt,
                rate,
                amount,
                ceiling,
                batchSize,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
