package com.acme.finance.cashmgmt.bankstatement.metric;

import com.acme.finance.kit.text.Text;

/** The record of a global bank statement profile and its current status. */
public final class GlobalBankStatementProfile {
    private String code;
    private final String title;
    private int startsAt;
    private final String ledgerCode;
    private int expiresAt;
    private GlobalBankStatementProfileStatus status;

    public GlobalBankStatementProfile(
            String code,
            String title,
            int startsAt,
            String ledgerCode,
            int expiresAt,
            GlobalBankStatementProfileStatus status) {
        this.code = code;
        this.title = title;
        this.startsAt = startsAt;
        this.ledgerCode = ledgerCode;
        this.expiresAt = expiresAt;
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

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public GlobalBankStatementProfileStatus getStatus() {
        return status;
    }

    public void setStatus(GlobalBankStatementProfileStatus status) {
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

    public boolean canMoveTo(GlobalBankStatementProfileStatus next) {
        switch (status) {
            case OPEN -> {
                switch (next) {
                    case IN_REVIEW -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == GlobalBankStatementProfileStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(GlobalBankStatementProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("global bank statement profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double adjustedVolume() {
        return Math.round(((double) expiresAt - (double) startsAt) * 100.0) / 100.0;
    }

    public GlobalBankStatementProfile copy() {
        return new GlobalBankStatementProfile(code, title, startsAt, ledgerCode, expiresAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
