package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.text.Text;

/** A fund agreement. Its code is unique within a tenant. */
public final class FundAgreement {
    private String code;
    private String title;
    private double interestRate;
    private int version;
    private int sequence;
    private FundAgreementStatus status;

    public FundAgreement(
            String code,
            String title,
            double interestRate,
            int version,
            int sequence,
            FundAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.interestRate = interestRate;
        this.version = version;
        this.sequence = sequence;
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

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getSequence() {
        return sequence;
    }

    public void setSequence(int sequence) {
        this.sequence = sequence;
    }

    public FundAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(FundAgreementStatus status) {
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

    public boolean canMoveTo(FundAgreementStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == FundAgreementStatus.IN_PROGRESS;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == FundAgreementStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(FundAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("fund agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "fund agreement", code);
    }

    public double netVolume() {
        return Math.round((double) sequence * (double) version * 100.0) / 100.0;
    }

    public FundAgreement copy() {
        return new FundAgreement(code, title, interestRate, version, sequence, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
