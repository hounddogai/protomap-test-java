package com.acme.finance.taxops.taxreturn.returngroup;

import com.acme.finance.kit.text.Text;

/** A tax return variance. Its code is unique within a tenant. */
public final class TaxReturnVariance {
    private String code;
    private final String title;
    private final double ratio;
    private int revision;
    private String ownerId;
    private String country;
    private final String externalRef;
    private double principal;
    private final String source;
    private final int graceDays;
    private TaxReturnVarianceStatus status;

    public TaxReturnVariance(
            String code,
            String title,
            double ratio,
            int revision,
            String ownerId,
            String country,
            String externalRef,
            double principal,
            String source,
            int graceDays,
            TaxReturnVarianceStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.revision = revision;
        this.ownerId = ownerId;
        this.country = country;
        this.externalRef = externalRef;
        this.principal = principal;
        this.source = source;
        this.graceDays = graceDays;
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

    public double getRatio() {
        return ratio;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public String getSource() {
        return source;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public TaxReturnVarianceStatus getStatus() {
        return status;
    }

    public void setStatus(TaxReturnVarianceStatus status) {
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

    public boolean canMoveTo(TaxReturnVarianceStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case SCHEDULED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                return next == TaxReturnVarianceStatus.COMPLETED;
            }
            case IN_PROGRESS -> {
                switch (next) {
                    case COMPLETED, CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case COMPLETED -> {
                return next == TaxReturnVarianceStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(TaxReturnVarianceStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tax return variance %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double weightedVolume() {
        return Math.round(ratio * principal * 100.0) / 100.0;
    }

    public TaxReturnVariance copy() {
        return new TaxReturnVariance(
                code,
                title,
                ratio,
                revision,
                ownerId,
                country,
                externalRef,
                principal,
                source,
                graceDays,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
