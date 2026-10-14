package com.acme.finance.investor.capitalcall.budget;

import com.acme.finance.kit.text.Text;

/** One capital call digest, with what the planners need to act on it. */
public final class CapitalCallDigest {
    private final String code;
    private final String label;
    private final String region;
    private int updatedAt;
    private final String invoiceRef;
    private final double taxRate;
    private final int tenorDays;
    private final String unit;
    private final double score;
    private final double ratio;
    private final int createdAt;
    private CapitalCallDigestStatus status;

    public CapitalCallDigest(
            String code,
            String label,
            String region,
            int updatedAt,
            String invoiceRef,
            double taxRate,
            int tenorDays,
            String unit,
            double score,
            double ratio,
            int createdAt,
            CapitalCallDigestStatus status) {
        this.code = code;
        this.label = label;
        this.region = region;
        this.updatedAt = updatedAt;
        this.invoiceRef = invoiceRef;
        this.taxRate = taxRate;
        this.tenorDays = tenorDays;
        this.unit = unit;
        this.score = score;
        this.ratio = ratio;
        this.createdAt = createdAt;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getLabel() {
        return label;
    }

    public String getRegion() {
        return region;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public double getTaxRate() {
        return taxRate;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public String getUnit() {
        return unit;
    }

    public double getScore() {
        return score;
    }

    public double getRatio() {
        return ratio;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public CapitalCallDigestStatus getStatus() {
        return status;
    }

    public void setStatus(CapitalCallDigestStatus status) {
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

    public boolean canMoveTo(CapitalCallDigestStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case RUNNING, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                switch (next) {
                    case RUNNING, DONE -> {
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
                return next == CapitalCallDigestStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(CapitalCallDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("capital call digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s / %s", code, label);
    }

    public double weightedVolume() {
        return Math.round((score - (double) createdAt) * 100.0) / 100.0;
    }

    public CapitalCallDigest copy() {
        return new CapitalCallDigest(
                code,
                label,
                region,
                updatedAt,
                invoiceRef,
                taxRate,
                tenorDays,
                unit,
                score,
                ratio,
                createdAt,
                status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
