package com.acme.finance.fpna.variance.draft;

import com.acme.finance.kit.text.Text;

/** One rolling variance draft, with what the planners need to act on it. */
public final class RollingVarianceDraft {
    private final String code;
    private final String name;
    private String fiscalPeriod;
    private int revision;
    private final double cost;
    private final String unit;
    private int createdAt;
    private final String description;
    private int version;
    private RollingVarianceDraftStatus status;

    public RollingVarianceDraft(
            String code,
            String name,
            String fiscalPeriod,
            int revision,
            double cost,
            String unit,
            int createdAt,
            String description,
            int version,
            RollingVarianceDraftStatus status) {
        this.code = code;
        this.name = name;
        this.fiscalPeriod = fiscalPeriod;
        this.revision = revision;
        this.cost = cost;
        this.unit = unit;
        this.createdAt = createdAt;
        this.description = description;
        this.version = version;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getCost() {
        return cost;
    }

    public String getUnit() {
        return unit;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getDescription() {
        return description;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public RollingVarianceDraftStatus getStatus() {
        return status;
    }

    public void setStatus(RollingVarianceDraftStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case STOPPED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(RollingVarianceDraftStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case WARMING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                return next == RollingVarianceDraftStatus.DRAINING;
            }
            case READY -> {
                return next == RollingVarianceDraftStatus.STOPPED;
            }
            case DRAINING -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(RollingVarianceDraftStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling variance draft %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String label() {
        return String.format("%s [%s]", code, name);
    }

    public double projectedLoad() {
        return Math.round(((double) createdAt - cost) * 100.0) / 100.0;
    }

    public RollingVarianceDraft copy() {
        return new RollingVarianceDraft(
                code,
                name,
                fiscalPeriod,
                revision,
                cost,
                unit,
                createdAt,
                description,
                version,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
