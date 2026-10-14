package com.acme.finance.regreport.attestation.allocation;

import com.acme.finance.kit.text.Text;

/** One attestation target, with what the planners need to act on it. */
public final class AttestationTarget {
    private String code;
    private String title;
    private final double principal;
    private double amount;
    private final String reviewer;
    private AttestationTargetStatus status;

    public AttestationTarget(
            String code,
            String title,
            double principal,
            double amount,
            String reviewer,
            AttestationTargetStatus status) {
        this.code = code;
        this.title = title;
        this.principal = principal;
        this.amount = amount;
        this.reviewer = reviewer;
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

    public double getPrincipal() {
        return principal;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public String getReviewer() {
        return reviewer;
    }

    public AttestationTargetStatus getStatus() {
        return status;
    }

    public void setStatus(AttestationTargetStatus status) {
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

    public boolean canMoveTo(AttestationTargetStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == AttestationTargetStatus.RUNNING || next == AttestationTargetStatus.FAILED;
            }
            case RUNNING -> {
                return next == AttestationTargetStatus.DONE;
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

    public void moveTo(AttestationTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("attestation target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedTotal() {
        return Math.round((amount - principal) * 100.0) / 100.0;
    }

    public AttestationTarget copy() {
        return new AttestationTarget(code, title, principal, amount, reviewer, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
