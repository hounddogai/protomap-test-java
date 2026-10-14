package com.acme.finance.cashmgmt.liquidity.quota;

import com.acme.finance.kit.text.Text;

/** One liquidity entry, with what the planners need to act on it. */
public final class LiquidityEntry {
    private String code;
    private String title;
    private double weight;
    private String currency;
    private int endsAt;
    private LiquidityEntryStatus status;

    public LiquidityEntry(
            String code,
            String title,
            double weight,
            String currency,
            int endsAt,
            LiquidityEntryStatus status) {
        this.code = code;
        this.title = title;
        this.weight = weight;
        this.currency = currency;
        this.endsAt = endsAt;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public String getCurrency() {
        return currency;
    }

    public void setCurrency(String currency) {
        this.currency = currency;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public LiquidityEntryStatus getStatus() {
        return status;
    }

    public void setStatus(LiquidityEntryStatus status) {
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

    public boolean canMoveTo(LiquidityEntryStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == LiquidityEntryStatus.REVOKED || next == LiquidityEntryStatus.EXPIRED;
            }
            case REVOKED -> {
                return next == LiquidityEntryStatus.EXPIRED;
            }
        }
        return false;
    }

    public void moveTo(LiquidityEntryStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("liquidity entry %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveTotal() {
        return Math.round((weight - (double) endsAt) * 100.0) / 100.0;
    }

    public LiquidityEntry copy() {
        return new LiquidityEntry(code, title, weight, currency, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
