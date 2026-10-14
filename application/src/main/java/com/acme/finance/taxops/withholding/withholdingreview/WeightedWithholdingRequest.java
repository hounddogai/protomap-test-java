package com.acme.finance.taxops.withholding.withholdingreview;

import com.acme.finance.kit.text.Text;

/** One weighted withholding request, with what the planners need to act on it. */
public final class WeightedWithholdingRequest {
    private final String code;
    private final String title;
    private final String ledgerCode;
    private final double approvalLimit;
    private final String fiscalPeriod;
    private WeightedWithholdingRequestStatus status;

    public WeightedWithholdingRequest(
            String code,
            String title,
            String ledgerCode,
            double approvalLimit,
            String fiscalPeriod,
            WeightedWithholdingRequestStatus status) {
        this.code = code;
        this.title = title;
        this.ledgerCode = ledgerCode;
        this.approvalLimit = approvalLimit;
        this.fiscalPeriod = fiscalPeriod;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public WeightedWithholdingRequestStatus getStatus() {
        return status;
    }

    public void setStatus(WeightedWithholdingRequestStatus status) {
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

    public boolean canMoveTo(WeightedWithholdingRequestStatus next) {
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
                    case RESOLVED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                switch (next) {
                    case ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(WeightedWithholdingRequestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("weighted withholding request %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "weighted withholding request", code);
    }

    public double measuredValue() {
        return approvalLimit;
    }

    public WeightedWithholdingRequest copy() {
        return new WeightedWithholdingRequest(code, title, ledgerCode, approvalLimit, fiscalPeriod, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
