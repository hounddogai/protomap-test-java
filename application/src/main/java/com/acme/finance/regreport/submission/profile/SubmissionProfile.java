package com.acme.finance.regreport.submission.profile;

import com.acme.finance.kit.text.Text;

/** A submission profile as the submission team keeps it. */
public final class SubmissionProfile {
    private String code;
    private final String title;
    private String entityCode;
    private final int retries;
    private final String phone;
    private int revision;
    private final String fiscalPeriod;
    private final double floorValue;
    private final double approvalLimit;
    private final String glAccount;
    private SubmissionProfileStatus status;

    public SubmissionProfile(
            String code,
            String title,
            String entityCode,
            int retries,
            String phone,
            int revision,
            String fiscalPeriod,
            double floorValue,
            double approvalLimit,
            String glAccount,
            SubmissionProfileStatus status) {
        this.code = code;
        this.title = title;
        this.entityCode = entityCode;
        this.retries = retries;
        this.phone = phone;
        this.revision = revision;
        this.fiscalPeriod = fiscalPeriod;
        this.floorValue = floorValue;
        this.approvalLimit = approvalLimit;
        this.glAccount = glAccount;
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

    public String getEntityCode() {
        return entityCode;
    }

    public void setEntityCode(String entityCode) {
        this.entityCode = entityCode;
    }

    public int getRetries() {
        return retries;
    }

    public String getPhone() {
        return phone;
    }

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public double getFloorValue() {
        return floorValue;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public SubmissionProfileStatus getStatus() {
        return status;
    }

    public void setStatus(SubmissionProfileStatus status) {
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

    public boolean canMoveTo(SubmissionProfileStatus next) {
        switch (status) {
            case REQUESTED -> {
                switch (next) {
                    case GRANTED, REVOKED -> {
                        return true;
                    }
                }
                return false;
            }
            case GRANTED -> {
                return next == SubmissionProfileStatus.REVOKED;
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

    public void moveTo(SubmissionProfileStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("submission profile %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double projectedExposure() {
        return Math.round(((double) retries + approvalLimit) * 100.0) / 100.0;
    }

    public SubmissionProfile copy() {
        return new SubmissionProfile(
                code,
                title,
                entityCode,
                retries,
                phone,
                revision,
                fiscalPeriod,
                floorValue,
                approvalLimit,
                glAccount,
                status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
