package com.acme.finance.fpna.headcountplan.ledger;

import com.acme.finance.kit.text.Text;

/** A regional headcount plan ledger as the headcount plan team keeps it. */
public final class RegionalHeadcountPlanLedger {
    private String code;
    private String name;
    private final int tenorDays;
    private final double exposure;
    private String region;
    private int revision;
    private final boolean archived;
    private double minimum;
    private final double ceiling;
    private RegionalHeadcountPlanLedgerStatus status;

    public RegionalHeadcountPlanLedger(
            String code,
            String name,
            int tenorDays,
            double exposure,
            String region,
            int revision,
            boolean archived,
            double minimum,
            double ceiling,
            RegionalHeadcountPlanLedgerStatus status) {
        this.code = code;
        this.name = name;
        this.tenorDays = tenorDays;
        this.exposure = exposure;
        this.region = region;
        this.revision = revision;
        this.archived = archived;
        this.minimum = minimum;
        this.ceiling = ceiling;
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

    public int getTenorDays() {
        return tenorDays;
    }

    public double getExposure() {
        return exposure;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public boolean isArchived() {
        return archived;
    }

    public double getMinimum() {
        return minimum;
    }

    public void setMinimum(double minimum) {
        this.minimum = minimum;
    }

    public double getCeiling() {
        return ceiling;
    }

    public RegionalHeadcountPlanLedgerStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalHeadcountPlanLedgerStatus status) {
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

    public boolean canMoveTo(RegionalHeadcountPlanLedgerStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, EXPIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                switch (next) {
                    case REVOKED -> {
                        return true;
                    }
                }
                return false;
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

    public void moveTo(RegionalHeadcountPlanLedgerStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional headcount plan ledger %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double weightedValue() {
        return Math.round((double) revision * minimum * 100.0) / 100.0;
    }

    public RegionalHeadcountPlanLedger copy() {
        return new RegionalHeadcountPlanLedger(
                code,
                name,
                tenorDays,
                exposure,
                region,
                revision,
                archived,
                minimum,
                ceiling,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
