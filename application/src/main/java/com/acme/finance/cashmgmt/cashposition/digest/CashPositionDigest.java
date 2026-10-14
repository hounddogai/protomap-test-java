package com.acme.finance.cashmgmt.cashposition.digest;

import com.acme.finance.kit.text.Text;

/** A cash position digest as the cash position team keeps it. */
public final class CashPositionDigest {
    private String code;
    private String title;
    private String glAccount;
    private String summary;
    private final double budget;
    private final double margin;
    private CashPositionDigestStatus status;

    public CashPositionDigest(
            String code,
            String title,
            String glAccount,
            String summary,
            double budget,
            double margin,
            CashPositionDigestStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.summary = summary;
        this.budget = budget;
        this.margin = margin;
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

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public String getSummary() {
        return summary;
    }

    public void setSummary(String summary) {
        this.summary = summary;
    }

    public double getBudget() {
        return budget;
    }

    public double getMargin() {
        return margin;
    }

    public CashPositionDigestStatus getStatus() {
        return status;
    }

    public void setStatus(CashPositionDigestStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CLOSED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CashPositionDigestStatus next) {
        switch (status) {
            case DRAFT -> {
                return next == CashPositionDigestStatus.PENDING || next == CashPositionDigestStatus.CLOSED;
            }
            case PENDING -> {
                switch (next) {
                    case SUSPENDED, CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
            case ACTIVE -> {
                return next == CashPositionDigestStatus.SUSPENDED || next == CashPositionDigestStatus.CLOSED;
            }
            case SUSPENDED -> {
                switch (next) {
                    case CLOSED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CashPositionDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("cash position digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double projectedVolume() {
        return Math.round((margin + budget) * 100.0) / 100.0;
    }

    public CashPositionDigest copy() {
        return new CashPositionDigest(code, title, glAccount, summary, budget, margin, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
