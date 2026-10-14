package com.acme.finance.fpna.variance.bundle;

import com.acme.finance.kit.text.Text;

/** A variance quota. Its code is unique within a tenant. */
public final class VarianceQuota {
    private final String code;
    private final String name;
    private final double discount;
    private final double taxRate;
    private final int graceDays;
    private int revision;
    private final double exposure;
    private int startsAt;
    private final String label;
    private VarianceQuotaStatus status;

    public VarianceQuota(
            String code,
            String name,
            double discount,
            double taxRate,
            int graceDays,
            int revision,
            double exposure,
            int startsAt,
            String label,
            VarianceQuotaStatus status) {
        this.code = code;
        this.name = name;
        this.discount = discount;
        this.taxRate = taxRate;
        this.graceDays = graceDays;
        this.revision = revision;
        this.exposure = exposure;
        this.startsAt = startsAt;
        this.label = label;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public double getDiscount() {
        return discount;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getExposure() {
        return exposure;
    }

    public int getStartsAt() {
        return startsAt;
    }

    public void setStartsAt(int startsAt) {
        this.startsAt = startsAt;
    }

    public String getLabel() {
        return label;
    }

    public VarianceQuotaStatus getStatus() {
        return status;
    }

    public void setStatus(VarianceQuotaStatus status) {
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

    public boolean canMoveTo(VarianceQuotaStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == VarianceQuotaStatus.APPROVED || next == VarianceQuotaStatus.REJECTED;
            }
            case APPROVED -> {
                return next == VarianceQuotaStatus.REJECTED;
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

    public void moveTo(VarianceQuotaStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("variance quota %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.startsAt = (int) (System.currentTimeMillis() / 1000L);
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, name);
    }

    public double effectiveLoad() {
        return Math.round(((double) revision - (double) startsAt) * 100.0) / 100.0;
    }

    public VarianceQuota copy() {
        return new VarianceQuota(code, name, discount, taxRate, graceDays, revision, exposure, startsAt, label, status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
