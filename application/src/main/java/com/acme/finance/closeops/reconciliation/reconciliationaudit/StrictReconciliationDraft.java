package com.acme.finance.closeops.reconciliation.reconciliationaudit;

import com.acme.finance.kit.text.Text;

/** The record of a strict reconciliation draft and its current status. */
public final class StrictReconciliationDraft {
    private String code;
    private final String title;
    private final double ratio;
    private final String ledgerCode;
    private String description;
    private final double margin;
    private final boolean approved;
    private final boolean pinned;
    private StrictReconciliationDraftStatus status;

    public StrictReconciliationDraft(
            String code,
            String title,
            double ratio,
            String ledgerCode,
            String description,
            double margin,
            boolean approved,
            boolean pinned,
            StrictReconciliationDraftStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.ledgerCode = ledgerCode;
        this.description = description;
        this.margin = margin;
        this.approved = approved;
        this.pinned = pinned;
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

    public double getRatio() {
        return ratio;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getMargin() {
        return margin;
    }

    public boolean isApproved() {
        return approved;
    }

    public boolean isPinned() {
        return pinned;
    }

    public StrictReconciliationDraftStatus getStatus() {
        return status;
    }

    public void setStatus(StrictReconciliationDraftStatus status) {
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

    public boolean canMoveTo(StrictReconciliationDraftStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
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

    public void moveTo(StrictReconciliationDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("strict reconciliation draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedLoad() {
        return Math.round(margin * ratio * 100.0) / 100.0;
    }

    public StrictReconciliationDraft copy() {
        return new StrictReconciliationDraft(
                code,
                title,
                ratio,
                ledgerCode,
                description,
                margin,
                approved,
                pinned,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
