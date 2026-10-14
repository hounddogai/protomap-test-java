package com.acme.finance.investor.allocation.profile;

import com.acme.finance.kit.text.Text;

/** A allocation profile as the allocation team keeps it. */
public final class AllocationProfile {
    private final String code;
    private String name;
    private double ceiling;
    private final String ledgerCode;
    private final double interestRate;
    private final String entityCode;
    private final String title;
    private final String reviewer;
    private final double minimum;
    private double rate;
    private final String costCenter;
    private AllocationProfileStatus status;

    public AllocationProfile(
            String code,
            String name,
            double ceiling,
            String ledgerCode,
            double interestRate,
            String entityCode,
            String title,
            String reviewer,
            double minimum,
            double rate,
            String costCenter,
            AllocationProfileStatus status) {
        this.code = code;
        this.name = name;
        this.ceiling = ceiling;
        this.ledgerCode = ledgerCode;
        this.interestRate = interestRate;
        this.entityCode = entityCode;
        this.title = title;
        this.reviewer = reviewer;
        this.minimum = minimum;
        this.rate = rate;
        this.costCenter = costCenter;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getCeiling() {
        return ceiling;
    }

    public void setCeiling(double ceiling) {
        this.ceiling = ceiling;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public String getTitle() {
        return title;
    }

    public String getReviewer() {
        return reviewer;
    }

    public double getMinimum() {
        return minimum;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public AllocationProfileStatus getStatus() {
        return status;
    }

    public void setStatus(AllocationProfileStatus status) {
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

    public boolean canMoveTo(AllocationProfileStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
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
                return next == AllocationProfileStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(AllocationProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("allocation profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s / %s", code, name);
    }

    public double weightedLoad() {
        return Math.round(ceiling * minimum * 100.0) / 100.0;
    }

    public AllocationProfile copy() {
        return new AllocationProfile(
                code,
                name,
                ceiling,
                ledgerCode,
                interestRate,
                entityCode,
                title,
                reviewer,
                minimum,
                rate,
                costCenter,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
