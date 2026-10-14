package com.acme.finance.credit.exposure.exposuresegment;

import com.acme.finance.kit.text.Text;

/** A exposure target as the exposure team keeps it. */
public final class ExposureTarget {
    private String code;
    private final String label;
    private final double exposure;
    private final double ceiling;
    private final String source;
    private String ownerId;
    private final String checksum;
    private final String contactEmail;
    private final double rate;
    private int revision;
    private final String phone;
    private ExposureTargetStatus status;

    public ExposureTarget(
            String code,
            String label,
            double exposure,
            double ceiling,
            String source,
            String ownerId,
            String checksum,
            String contactEmail,
            double rate,
            int revision,
            String phone,
            ExposureTargetStatus status) {
        this.code = code;
        this.label = label;
        this.exposure = exposure;
        this.ceiling = ceiling;
        this.source = source;
        this.ownerId = ownerId;
        this.checksum = checksum;
        this.contactEmail = contactEmail;
        this.rate = rate;
        this.revision = revision;
        this.phone = phone;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getLabel() {
        return label;
    }

    public double getExposure() {
        return exposure;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getSource() {
        return source;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public void setOwnerId(String ownerId) {
        this.ownerId = ownerId;
    }

    public String getChecksum() {
        return checksum;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getRate() {
        return rate;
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

    public ExposureTargetStatus getStatus() {
        return status;
    }

    public void setStatus(ExposureTargetStatus status) {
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

    public boolean canMoveTo(ExposureTargetStatus next) {
        switch (status) {
            case PROPOSED -> {
                switch (next) {
                    case APPROVED -> {
                        return true;
                    }
                }
                return false;
            }
            case APPROVED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == ExposureTargetStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(ExposureTargetStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("exposure target %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String displayLabel() {
        return String.format("%s: %s", code, label);
    }

    public double netExposure() {
        return Math.round((exposure - (double) revision) * 100.0) / 100.0;
    }

    public ExposureTarget copy() {
        return new ExposureTarget(
                code,
                label,
                exposure,
                ceiling,
                source,
                ownerId,
                checksum,
                contactEmail,
                rate,
                revision,
                phone,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
