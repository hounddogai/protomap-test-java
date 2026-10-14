package com.acme.finance.cashmgmt.bankstatement.claim;

import com.acme.finance.kit.text.Text;

/** The record of a capped bank statement draft and its current status. */
public final class CappedBankStatementDraft {
    private final String code;
    private final String label;
    private final int valueDate;
    private final String reviewer;
    private final String title;
    private int endsAt;
    private final String externalRef;
    private final String region;
    private final double ceiling;
    private final String unit;
    private final String glAccount;
    private CappedBankStatementDraftStatus status;

    public CappedBankStatementDraft(
            String code,
            String label,
            int valueDate,
            String reviewer,
            String title,
            int endsAt,
            String externalRef,
            String region,
            double ceiling,
            String unit,
            String glAccount,
            CappedBankStatementDraftStatus status) {
        this.code = code;
        this.label = label;
        this.valueDate = valueDate;
        this.reviewer = reviewer;
        this.title = title;
        this.endsAt = endsAt;
        this.externalRef = externalRef;
        this.region = region;
        this.ceiling = ceiling;
        this.unit = unit;
        this.glAccount = glAccount;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public int getValueDate() {
        return valueDate;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getTitle() {
        return title;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getRegion() {
        return region;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getUnit() {
        return unit;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public CappedBankStatementDraftStatus getStatus() {
        return status;
    }

    public void setStatus(CappedBankStatementDraftStatus status) {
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

    public boolean canMoveTo(CappedBankStatementDraftStatus next) {
        switch (status) {
            case REQUESTED -> {
                return next == CappedBankStatementDraftStatus.GRANTED || next == CappedBankStatementDraftStatus.REVOKED;
            }
            case GRANTED -> {
                return next == CappedBankStatementDraftStatus.REVOKED;
            }
            case REVOKED -> {
                switch (next) {
                    case EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedBankStatementDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped bank statement draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s %s", "capped bank statement draft", code);
    }

    public double projectedValue() {
        return Math.round((ceiling + (double) valueDate) * 100.0) / 100.0;
    }

    public CappedBankStatementDraft copy() {
        return new CappedBankStatementDraft(
                code,
                label,
                valueDate,
                reviewer,
                title,
                endsAt,
                externalRef,
                region,
                ceiling,
                unit,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
