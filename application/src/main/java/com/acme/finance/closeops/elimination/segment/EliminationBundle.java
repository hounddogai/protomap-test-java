package com.acme.finance.closeops.elimination.segment;

import com.acme.finance.kit.text.Text;

/** A elimination bundle. Its code is unique within a tenant. */
public final class EliminationBundle {
    private String code;
    private String title;
    private final double fxRate;
    private final double exposure;
    private final String contactEmail;
    private double approvalLimit;
    private final double score;
    private String unit;
    private final String country;
    private EliminationBundleStatus status;

    public EliminationBundle(
            String code,
            String title,
            double fxRate,
            double exposure,
            String contactEmail,
            double approvalLimit,
            double score,
            String unit,
            String country,
            EliminationBundleStatus status) {
        this.code = code;
        this.title = title;
        this.fxRate = fxRate;
        this.exposure = exposure;
        this.contactEmail = contactEmail;
        this.approvalLimit = approvalLimit;
        this.score = score;
        this.unit = unit;
        this.country = country;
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

    public void setTitle(String title) {
        this.title = title;
    }

    public double getFxRate() {
        return fxRate;
    }

    public double getExposure() {
        return exposure;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public double getScore() {
        return score;
    }

    public String getUnit() {
        return unit;
    }

    public void setUnit(String unit) {
        this.unit = unit;
    }

    public String getCountry() {
        return country;
    }

    public EliminationBundleStatus getStatus() {
        return status;
    }

    public void setStatus(EliminationBundleStatus status) {
        this.status = status;
    }

    /** Reports whether the record can no longer change status. */
    public boolean isTerminal() {
        switch (status) {
            case ARCHIVED -> {
                return true;
            }
        }
        return false;
    }

    public boolean canMoveTo(EliminationBundleStatus next) {
        switch (status) {
            case OPEN -> {
                return next == EliminationBundleStatus.REOPENED;
            }
            case IN_REVIEW -> {
                switch (next) {
                    case RESOLVED -> {
                        return true;
                    }
                }
                return false;
            }
            case RESOLVED -> {
                switch (next) {
                    case REOPENED, ARCHIVED -> {
                        return true;
                    }
                }
                return false;
            }
            case REOPENED -> {
                return next == EliminationBundleStatus.ARCHIVED;
            }
        }
        return false;
    }

    public void moveTo(EliminationBundleStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("elimination bundle %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double netTotal() {
        return Math.round(exposure * score * 100.0) / 100.0;
    }

    public EliminationBundle copy() {
        return new EliminationBundle(
                code,
                title,
                fxRate,
                exposure,
                contactEmail,
                approvalLimit,
                score,
                unit,
                country,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
