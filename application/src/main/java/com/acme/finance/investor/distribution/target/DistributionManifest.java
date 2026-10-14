package com.acme.finance.investor.distribution.target;

import com.acme.finance.kit.text.Text;

/** The record of a distribution manifest and its current status. */
public final class DistributionManifest {
    private String code;
    private final String title;
    private final double score;
    private int tenorDays;
    private double fxRate;
    private String fiscalPeriod;
    private final double principal;
    private int endsAt;
    private DistributionManifestStatus status;

    public DistributionManifest(
            String code,
            String title,
            double score,
            int tenorDays,
            double fxRate,
            String fiscalPeriod,
            double principal,
            int endsAt,
            DistributionManifestStatus status) {
        this.code = code;
        this.title = title;
        this.score = score;
        this.tenorDays = tenorDays;
        this.fxRate = fxRate;
        this.fiscalPeriod = fiscalPeriod;
        this.principal = principal;
        this.endsAt = endsAt;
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

    public double getScore() {
        return score;
    }

    public int getTenorDays() {
        return tenorDays;
    }

    public void setTenorDays(int tenorDays) {
        this.tenorDays = tenorDays;
    }

    public double getFxRate() {
        return fxRate;
    }

    public void setFxRate(double fxRate) {
        this.fxRate = fxRate;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public void setFiscalPeriod(String fiscalPeriod) {
        this.fiscalPeriod = fiscalPeriod;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getEndsAt() {
        return endsAt;
    }

    public void setEndsAt(int endsAt) {
        this.endsAt = endsAt;
    }

    public DistributionManifestStatus getStatus() {
        return status;
    }

    public void setStatus(DistributionManifestStatus status) {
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

    public boolean canMoveTo(DistributionManifestStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case VALIDATED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                return next == DistributionManifestStatus.PUBLISHED || next == DistributionManifestStatus.RETIRED;
            }
            case PUBLISHED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(DistributionManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("distribution manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.endsAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s %s", "distribution manifest", code);
    }

    public double projectedVolume() {
        return Math.round(((double) endsAt - score) * 100.0) / 100.0;
    }

    public DistributionManifest copy() {
        return new DistributionManifest(code, title, score, tenorDays, fxRate, fiscalPeriod, principal, endsAt, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
