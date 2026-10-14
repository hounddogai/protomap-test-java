package com.acme.finance.closeops.elimination.ledger;

import com.acme.finance.kit.text.Text;

/** A elimination ledger. Its code is unique within a tenant. */
public final class EliminationLedger {
    private final String code;
    private String title;
    private final double score;
    private final double threshold;
    private final String label;
    private String phone;
    private final String ownerId;
    private final double minimum;
    private final boolean visible;
    private final String glAccount;
    private EliminationLedgerStatus status;

    public EliminationLedger(
            String code,
            String title,
            double score,
            double threshold,
            String label,
            String phone,
            String ownerId,
            double minimum,
            boolean visible,
            String glAccount,
            EliminationLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.threshold = threshold;
        this.label = label;
        this.phone = phone;
        this.ownerId = ownerId;
        this.minimum = minimum;
        this.visible = visible;
        this.glAccount = glAccount;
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

    public double getScore() {
        return score;
    }

    public double getThreshold() {
        return threshold;
    }

    public String getLabel() {
        return label;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public double getMinimum() {
        return minimum;
    }

    public boolean isVisible() {
        return visible;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public EliminationLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationLedgerStatus status) {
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

    public boolean canMoveTo(EliminationLedgerStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case REVOKED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == EliminationLedgerStatus.EXPIRED;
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

    public void moveTo(EliminationLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s %s", "elimination ledger", code);
    }

    public double adjustedExposure() {
        return Math.round(score * threshold * 100.0) / 100.0;
    }

    public EliminationLedger copy() {
        return new EliminationLedger(
                code,
                title,
                score,
                threshold,
                label,
                phone,
                ownerId,
                minimum,
                visible,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
