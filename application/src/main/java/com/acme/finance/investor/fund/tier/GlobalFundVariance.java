package com.acme.finance.investor.fund.tier;

import com.acme.finance.kit.text.Text;

/** A global fund variance. Its code is unique within a tenant. */
public final class GlobalFundVariance {
    private final String code;
    private String name;
    private String label;
    private int quantity;
    private final int limit;
    private double score;
    private int windowDays;
    private GlobalFundVarianceStatus status;

    public GlobalFundVariance(
            String code,
            String name,
            String label,
            int quantity,
            int limit,
            double score,
            int windowDays,
            GlobalFundVarianceStatus status) {
        this.code = code;
        this.name = name;
        this.label = label;
        this.quantity = quantity;
        this.limit = limit;
        this.score = score;
        this.windowDays = windowDays;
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

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    public int getLimit() {
        return limit;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public GlobalFundVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalFundVarianceStatus status) {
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

    public boolean canMoveTo(GlobalFundVarianceStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == GlobalFundVarianceStatus.APPROVED;
            }
            case APPROVED -> {
                return next == GlobalFundVarianceStatus.REJECTED || next == GlobalFundVarianceStatus.WITHDRAWN;
            }
            case REJECTED -> {
                return next == GlobalFundVarianceStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(GlobalFundVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global fund variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "global fund variance", code);
    }

    public double netTotal() {
        return Math.round(score * (double) windowDays * 100.0) / 100.0;
    }

    public GlobalFundVariance copy() {
        return new GlobalFundVariance(code, name, label, quantity, limit, score, windowDays, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
