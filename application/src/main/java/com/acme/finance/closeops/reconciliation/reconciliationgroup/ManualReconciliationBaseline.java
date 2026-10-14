package com.acme.finance.closeops.reconciliation.reconciliationgroup;

import com.acme.finance.kit.text.Text;

/** The record of a manual reconciliation baseline and its current status. */
public final class ManualReconciliationBaseline {
    private String code;
    private String title;
    private final String category;
    private String checksum;
    private double margin;
    private ManualReconciliationBaselineStatus status;

    public ManualReconciliationBaseline(
            String code,
            String title,
            String category,
            String checksum,
            double margin,
            ManualReconciliationBaselineStatus status) {
        this.code = code;
        this.title = title;
        this.category = category;
        this.checksum = checksum;
        this.margin = margin;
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

    public String getCategory() {
        return category;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getMargin() {
        return margin;
    }

    public void setMargin(double margin) {
        this.margin = margin;
    }

    public ManualReconciliationBaselineStatus getStatus() {
        return status;
    }

    public void setStatus(ManualReconciliationBaselineStatus status) {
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

    public boolean canMoveTo(ManualReconciliationBaselineStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                return next == ManualReconciliationBaselineStatus.REJECTED;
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

    public void moveTo(ManualReconciliationBaselineStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual reconciliation baseline %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, title);
    }

    public double measuredValue() {
        return margin;
    }

    public ManualReconciliationBaseline copy() {
        return new ManualReconciliationBaseline(code, title, category, checksum, margin, status);
    }

    public String groupKey() {
        return Text.normalize(category);
    }
}
