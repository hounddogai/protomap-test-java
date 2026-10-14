package com.acme.finance.credit.collateral.estimate;

import com.acme.finance.kit.text.Text;

/** A tiered collateral target. Its code is unique within a tenant. */
public final class TieredCollateralTarget {
    private String code;
    private String label;
    private final String name;
    private final boolean approved;
    private final double interestRate;
    private int graceDays;
    private String ledgerCode;
    private final double margin;
    private final double rate;
    private TieredCollateralTargetStatus status;

    public TieredCollateralTarget(
            String code,
            String label,
            String name,
            boolean approved,
            double interestRate,
            int graceDays,
            String ledgerCode,
            double margin,
            double rate,
            TieredCollateralTargetStatus status) {
        this.code = code;
        this.label = label;
        this.name = name;
        this.approved = approved;
        this.interestRate = interestRate;
        this.graceDays = graceDays;
        this.ledgerCode = ledgerCode;
        this.margin = margin;
        this.rate = rate;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public void setLabel(String label) {
        this.label = label;
    }

    public String getName() {
        return name;
    }

    public boolean isApproved() {
        return approved;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public void setGraceDays(int graceDays) {
        this.graceDays = graceDays;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public void setLedgerCode(String ledgerCode) {
        this.ledgerCode = ledgerCode;
    }

    public double getMargin() {
        return margin;
    }

    public double getRate() {
        return rate;
    }

    public TieredCollateralTargetStatus getStatus() {
        return status;
    }

    public void setStatus(TieredCollateralTargetStatus status) {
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

    public boolean canMoveTo(TieredCollateralTargetStatus next) {
        switch (status) {
            case NEW -> {
                return next == TieredCollateralTargetStatus.DONE;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case RUNNING -> {
                switch (next) {
                    case DONE, FAILED -> {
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

    public void moveTo(TieredCollateralTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered collateral target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double weightedExposure() {
        return Math.round((margin + interestRate) * 100.0) / 100.0;
    }

    public TieredCollateralTarget copy() {
        return new TieredCollateralTarget(
                code,
                label,
                name,
                approved,
                interestRate,
                graceDays,
                ledgerCode,
                margin,
                rate,
                status);
    }

    public String groupKey() {
        return Text.normalize(label);
    }
}
