package com.acme.finance.credit.creditline.bundle;

import com.acme.finance.kit.text.Text;

/** One credit line bundle, with what the planners need to act on it. */
public final class CreditLineBundle {
    private final String code;
    private final String title;
    private final double exposure;
    private final int quantity;
    private int revision;
    private final String category;
    private final String externalRef;
    private final String notes;
    private CreditLineBundleStatus status;

    public CreditLineBundle(
            String code,
            String title,
            double exposure,
            int quantity,
            int revision,
            String category,
            String externalRef,
            String notes,
            CreditLineBundleStatus status) {
        this.code = code;
        this.title = title;
        this.exposure = exposure;
        this.quantity = quantity;
        this.revision = revision;
        this.category = category;
        this.externalRef = externalRef;
        this.notes = notes;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public double getExposure() {
        return exposure;
    }

    public int getQuantity() {
        return quantity;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getCategory() {
        return category;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getNotes() {
        return notes;
    }

    public CreditLineBundleStatus getStatus() {
        return status;
    }

    public void setStatus(CreditLineBundleStatus status) {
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

    public boolean canMoveTo(CreditLineBundleStatus next) {
        switch (status) {
            case NEW -> {
                return next == CreditLineBundleStatus.QUEUED || next == CreditLineBundleStatus.FAILED;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case FAILED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(CreditLineBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("credit line bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netLoad() {
        return Math.round((double) quantity * exposure * 100.0) / 100.0;
    }

    public CreditLineBundle copy() {
        return new CreditLineBundle(code, title, exposure, quantity, revision, category, externalRef, notes, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
