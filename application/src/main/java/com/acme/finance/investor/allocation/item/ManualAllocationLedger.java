package com.acme.finance.investor.allocation.item;

import com.acme.finance.kit.text.Text;

/** One manual allocation ledger, with what the planners need to act on it. */
public final class ManualAllocationLedger {
    private String code;
    private final String title;
    private final double margin;
    private String region;
    private final int retries;
    private String label;
    private final boolean visible;
    private ManualAllocationLedgerStatus status;

    public ManualAllocationLedger(
            String code,
            String title,
            double margin,
            String region,
            int retries,
            String label,
            boolean visible,
            ManualAllocationLedgerStatus status) {
        this.code = code;
        this.title = title;
        this.margin = margin;
        this.region = region;
        this.retries = retries;
        this.label = label;
        this.visible = visible;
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

    public double getMargin() {
        return margin;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getRetries() {
        return retries;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public boolean isVisible() {
        return visible;
    }

    public ManualAllocationLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(ManualAllocationLedgerStatus status) {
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

    public boolean canMoveTo(ManualAllocationLedgerStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == ManualAllocationLedgerStatus.REJECTED;
            }
            case APPROVED -> {
                return next == ManualAllocationLedgerStatus.WITHDRAWN;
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

    public void moveTo(ManualAllocationLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual allocation ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedExposure() {
        return Math.round((margin + (double) retries) * 100.0) / 100.0;
    }

    public ManualAllocationLedger copy() {
        return new ManualAllocationLedger(code, title, margin, region, retries, label, visible, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
