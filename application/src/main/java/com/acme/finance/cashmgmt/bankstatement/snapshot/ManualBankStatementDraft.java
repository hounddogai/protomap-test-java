package com.acme.finance.cashmgmt.bankstatement.snapshot;

import com.acme.finance.kit.text.Text;

/** A manual bank statement draft. Its code is unique within a tenant. */
public final class ManualBankStatementDraft {
    private final String code;
    private final String title;
    private final String country;
    private double margin;
    private final String summary;
    private final int valueDate;
    private ManualBankStatementDraftStatus status;

    public ManualBankStatementDraft(
            String code,
            String title,
            String country,
            double margin,
            String summary,
            int valueDate,
            ManualBankStatementDraftStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.margin = margin;
        this.summary = summary;
        this.valueDate = valueDate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getCountry() {
        return country;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public String getSummary() {
        return summary;
    }

    public int getValueDate() {
        return valueDate;
    }

    public ManualBankStatementDraftStatus getStatus() {
        return status;
    }

    public void setStatus(ManualBankStatementDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case FAILED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(ManualBankStatementDraftStatus next) {
        switch (status) {
            case NEW -> {
                return next == ManualBankStatementDraftStatus.QUEUED;
            }
            case QUEUED -> {
                return next == ManualBankStatementDraftStatus.RUNNING || next == ManualBankStatementDraftStatus.FAILED;
            }
            case RUNNING -> {
                return next == ManualBankStatementDraftStatus.FAILED;
            }
            case DONE -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(ManualBankStatementDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual bank statement draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netExposure() {
        return Math.round((margin - (double) valueDate) * 100.0) / 100.0;
    }

    public ManualBankStatementDraft copy() {
        return new ManualBankStatementDraft(code, title, country, margin, summary, valueDate, status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
