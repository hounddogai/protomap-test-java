package com.acme.finance.cashmgmt.liquidity.estimate;

import com.acme.finance.kit.text.Text;

/** A tiered liquidity preference. Its code is unique within a tenant. */
public final class TieredLiquidityPreference {
    private final String code;
    private final String label;
    private final int tenorDays;
    private final double score;
    private final int retries;
    private final String locale;
    private TieredLiquidityPreferenceStatus status;

    public TieredLiquidityPreference(
            String code,
            String label,
            int tenorDays,
            double score,
            int retries,
            String locale,
            TieredLiquidityPreferenceStatus status) {
        this.code = code;
        this.label = label;
        this.tenorDays = tenorDays;
        this.score = score;
        this.retries = retries;
        this.locale = locale;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getScore() {
        return score;
    }

    public int getRetries() {
        return retries;
    }

    public String getLocale() {
        return locale;
    }

    public TieredLiquidityPreferenceStatus getStatus() {
        return status;
    }

    public void setStatus(TieredLiquidityPreferenceStatus status) {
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

    public boolean canMoveTo(TieredLiquidityPreferenceStatus next) {
        switch (status) {
            case PLANNED -> {
                return next == TieredLiquidityPreferenceStatus.IN_PROGRESS;
            }
            case SCHEDULED -> {
                return next == TieredLiquidityPreferenceStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                return next == TieredLiquidityPreferenceStatus.COMPLETED || next == TieredLiquidityPreferenceStatus.CANCELLED;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(TieredLiquidityPreferenceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered liquidity preference %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double weightedTotal() {
        return Math.round(((double) retries + score) * 100.0) / 100.0;
    }

    public TieredLiquidityPreference copy() {
        return new TieredLiquidityPreference(code, label, tenorDays, score, retries, locale, status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
