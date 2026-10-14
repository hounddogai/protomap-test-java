package com.acme.finance.taxops.withholding.bundle;

import com.acme.finance.kit.text.Text;

/** One withholding manifest, with what the planners need to act on it. */
public final class WithholdingManifest {
    private String code;
    private String title;
    private int revision;
    private final double discount;
    private String country;
    private String checksum;
    private final double score;
    private int windowDays;
    private final String entityCode;
    private WithholdingManifestStatus status;

    public WithholdingManifest(
            String code,
            String title,
            int revision,
            double discount,
            String country,
            String checksum,
            double score,
            int windowDays,
            String entityCode,
            WithholdingManifestStatus status) {
        this.code = code;
        this.title = title;
        this.revision = revision;
        this.discount = discount;
        this.country = country;
        this.checksum = checksum;
        this.score = score;
        this.windowDays = windowDays;
        this.entityCode = entityCode;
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

    public int getRevision() {
        return revision;
    }

    public void setRevision(int revision) {
        this.revision = revision;
    }

    public double getDiscount() {
        return discount;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public double getScore() {
        return score;
    }

    public int getWindowDays() {
        return windowDays;
    }

    public void setWindowDays(int windowDays) {
        this.windowDays = windowDays;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public WithholdingManifestStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingManifestStatus status) {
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

    public boolean canMoveTo(WithholdingManifestStatus next) {
        switch (status) {
            case NEW -> {
                return next == WithholdingManifestStatus.QUEUED;
            }
            case QUEUED -> {
                switch (next) {
                    case DONE, FAILED -> {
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
                return next == WithholdingManifestStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(WithholdingManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.revision += 1;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double projectedTotal() {
        return Math.round((double) revision * discount * 100.0) / 100.0;
    }

    public WithholdingManifest copy() {
        return new WithholdingManifest(
                code,
                title,
                revision,
                discount,
                country,
                checksum,
                score,
                windowDays,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
