package com.acme.finance.investor.commitment.score;

import com.acme.finance.kit.text.Text;

/** One capped commitment mapping, with what the planners need to act on it. */
public final class CappedCommitmentMapping {
    private String code;
    private String name;
    private int revision;
    private final String phone;
    private double interestRate;
    private double floorValue;
    private final String title;
    private double fxRate;
    private final String ledgerCode;
    private CappedCommitmentMappingStatus status;

    public CappedCommitmentMapping(
            String code,
            String name,
            int revision,
            String phone,
            double interestRate,
            double floorValue,
            String title,
            double fxRate,
            String ledgerCode,
            CappedCommitmentMappingStatus status) {
        this.code = code;
        this.name = name;
        this.revision = revision;
        this.phone = phone;
        this.interestRate = interestRate;
        this.floorValue = floorValue;
        this.title = title;
        this.fxRate = fxRate;
        this.ledgerCode = ledgerCode;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getPhone() {
        return phone;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public void setFloorValue(double floorValue) {
        this.floorValue = floorValue;
    }

    public String getTitle() {
        return title;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getLedgerCode() {
        return ledgerCode;
    }

    public CappedCommitmentMappingStatus getStatus() {
        return status;
    }

    public void setStatus(CappedCommitmentMappingStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case CANCELLED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(CappedCommitmentMappingStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == CappedCommitmentMappingStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(CappedCommitmentMappingStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capped commitment mapping %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s %s", "capped commitment mapping", code);
    }

    public double projectedExposure() {
        return Math.round(interestRate * floorValue * 100.0) / 100.0;
    }

    public CappedCommitmentMapping copy() {
        return new CappedCommitmentMapping(
                code,
                name,
                revision,
                phone,
                interestRate,
                floorValue,
                title,
                fxRate,
                ledgerCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
