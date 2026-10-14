package com.acme.finance.fpna.allocation.agreement;

import com.acme.finance.kit.text.Text;

/** The record of a allocation agreement and its current status. */
public final class AllocationAgreement {
    private String code;
    private String name;
    private final int capacity;
    private final int sequence;
    private double score;
    private final double rate;
    private AllocationAgreementStatus status;

    public AllocationAgreement(
            String code,
            String name,
            int capacity,
            int sequence,
            double score,
            double rate,
            AllocationAgreementStatus status) {
        this.code = code;
        this.name = name;
        this.capacity = capacity;
        this.sequence = sequence;
        this.score = score;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getCapacity() {
        return capacity;
    }

    public int getSequence() {
        return sequence;
    }

    public double getScore() {
        return score;
    }

    public void setScore(double score) {
        this.score = score;
    }

    public double getRate() {
        return rate;
    }

    public AllocationAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationAgreementStatus status) {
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

    public boolean canMoveTo(AllocationAgreementStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, REJECTED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == AllocationAgreementStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(AllocationAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double netLoad() {
        return Math.round((double) capacity * (double) sequence * 100.0) / 100.0;
    }

    public AllocationAgreement copy() {
        return new AllocationAgreement(code, name, capacity, sequence, score, rate, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
