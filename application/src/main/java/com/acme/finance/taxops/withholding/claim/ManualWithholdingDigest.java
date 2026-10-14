package com.acme.finance.taxops.withholding.claim;

import com.acme.finance.kit.text.Text;

/** The record of a manual withholding digest and its current status. */
public final class ManualWithholdingDigest {
    private final String code;
    private final String name;
    private final int tenorDays;
    private final double margin;
    private final String source;
    private final double cost;
    private final boolean approved;
    private ManualWithholdingDigestStatus status;

    public ManualWithholdingDigest(
            String code,
            String name,
            int tenorDays,
            double margin,
            String source,
            double cost,
            boolean approved,
            ManualWithholdingDigestStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.margin = margin;
        this.source = source;
        this.cost = cost;
        this.approved = approved;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public double getMargin() {
        return margin;
    }

    public String getSource() {
        return source;
    }

    public double getCost() {
        return cost;
    }

    public boolean isApproved() {
        return approved;
    }

    public ManualWithholdingDigestStatus getStatus() {
        return status;
    }

    public void setStatus(ManualWithholdingDigestStatus status) {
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

    public boolean canMoveTo(ManualWithholdingDigestStatus next) {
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
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ManualWithholdingDigestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ManualWithholdingDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("manual withholding digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s: %s", code, name);
    }

    public double effectiveLoad() {
        return Math.round((cost + (double) tenorDays) * 100.0) / 100.0;
    }

    public ManualWithholdingDigest copy() {
        return new ManualWithholdingDigest(code, name, tenorDays, margin, source, cost, approved, status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
