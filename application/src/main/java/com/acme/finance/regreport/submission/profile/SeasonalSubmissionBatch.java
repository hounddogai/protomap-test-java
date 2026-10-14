package com.acme.finance.regreport.submission.profile;

import com.acme.finance.kit.text.Text;

/** One seasonal submission batch, with what the planners need to act on it. */
public final class SeasonalSubmissionBatch {
    private final String code;
    private String title;
    private String glAccount;
    private double interestRate;
    private final int tenorDays;
    private SeasonalSubmissionBatchStatus status;

    public SeasonalSubmissionBatch(
            String code,
            String title,
            String glAccount,
            double interestRate,
            int tenorDays,
            SeasonalSubmissionBatchStatus status) {
        this.code = code;
        this.title = title;
        this.glAccount = glAccount;
        this.interestRate = interestRate;
        this.tenorDays = tenorDays;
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

    public String getGlAccount() {
        return glAccount;
    }

    public void setGlAccount(String glAccount) {
        this.glAccount = glAccount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public SeasonalSubmissionBatchStatus getStatus() {
        return status;
    }

    public void setStatus(SeasonalSubmissionBatchStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case RETIRED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(SeasonalSubmissionBatchStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(SeasonalSubmissionBatchStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("seasonal submission batch %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "seasonal submission batch", code);
    }

    public double netTotal() {
        return Math.round(interestRate * (double) tenorDays * 100.0) / 100.0;
    }

    public SeasonalSubmissionBatch copy() {
        return new SeasonalSubmissionBatch(code, title, glAccount, interestRate, tenorDays, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
