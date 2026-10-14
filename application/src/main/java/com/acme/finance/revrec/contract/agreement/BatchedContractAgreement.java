package com.acme.finance.revrec.contract.agreement;

import com.acme.finance.kit.text.Text;

/** The record of a batched contract agreement and its current status. */
public final class BatchedContractAgreement {
    private final String code;
    private final String name;
    private final double score;
    private final double fxRate;
    private final String summary;
    private BatchedContractAgreementStatus status;

    public BatchedContractAgreement(
            String code,
            String name,
            double score,
            double fxRate,
            String summary,
            BatchedContractAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.fxRate = fxRate;
        this.summary = summary;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getScore() {
        return score;
    }

    public double getFxRate() {
        return fxRate;
    }

    public String getSummary() {
        return summary;
    }

    public BatchedContractAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedContractAgreementStatus status) {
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

    public boolean canMoveTo(BatchedContractAgreementStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == BatchedContractAgreementStatus.APPROVED || next == BatchedContractAgreementStatus.REJECTED;
            }
            case APPROVED -> {
                return next == BatchedContractAgreementStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedContractAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched contract agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveVolume() {
        return Math.round((score + fxRate) * 100.0) / 100.0;
    }

    public BatchedContractAgreement copy() {
        return new BatchedContractAgreement(code, name, score, fxRate, summary, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
