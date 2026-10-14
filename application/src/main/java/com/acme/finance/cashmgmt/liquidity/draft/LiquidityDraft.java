package com.acme.finance.cashmgmt.liquidity.draft;

import com.acme.finance.kit.text.Text;

/** The record of a liquidity draft and its current status. */
public final class LiquidityDraft {
    private final String code;
    private final String name;
    private final double taxRate;
    private final String checksum;
    private final double score;
    private final String category;
    private LiquidityDraftStatus status;

    public LiquidityDraft(
            String code,
            String name,
            double taxRate,
            String checksum,
            double score,
            String category,
            LiquidityDraftStatus status) {
        this.code = code;
        this.name = name;
        this.taxRate = taxRate;
        this.checksum = checksum;
        this.score = score;
        this.category = category;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public String getChecksum() {
        return checksum;
    }

    public double getScore() {
        return score;
    }

    public String getCategory() {
        return category;
    }

    public LiquidityDraftStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityDraftStatus status) {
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

    public boolean canMoveTo(LiquidityDraftStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == LiquidityDraftStatus.REVOKED;
            }
            case GRANTED -> {
                return next == LiquidityDraftStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == LiquidityDraftStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double projectedTotal() {
        return Math.round(taxRate * score * 100.0) / 100.0;
    }

    public LiquidityDraft copy() {
        return new LiquidityDraft(code, name, taxRate, checksum, score, category, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
