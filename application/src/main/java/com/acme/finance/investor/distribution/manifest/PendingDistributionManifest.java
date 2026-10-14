package com.acme.finance.investor.distribution.manifest;

import com.acme.finance.kit.text.Text;

/** One pending distribution manifest, with what the planners need to act on it. */
public final class PendingDistributionManifest {
    private String code;
    private final String title;
    private final String locale;
    private String externalRef;
    private final String unit;
    private final String reviewer;
    private final String contactEmail;
    private double amount;
    private PendingDistributionManifestStatus status;

    public PendingDistributionManifest(
            String code,
            String title,
            String locale,
            String externalRef,
            String unit,
            String reviewer,
            String contactEmail,
            double amount,
            PendingDistributionManifestStatus status) {
        this.code = code;
        this.title = title;
        this.locale = locale;
        this.externalRef = externalRef;
        this.unit = unit;
        this.reviewer = reviewer;
        this.contactEmail = contactEmail;
        this.amount = amount;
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

    public String getLocale() {
        return locale;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public void setExternalRef(String externalRef) {
        this.externalRef = externalRef;
    }

    public String getUnit() {
        return unit;
    }

    public String getReviewer() {
        return reviewer;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public PendingDistributionManifestStatus getStatus() {
        return status;
    }

    public void setStatus(PendingDistributionManifestStatus status) {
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

    public boolean canMoveTo(PendingDistributionManifestStatus next) {
        switch (status) {
            case IDLE -> {
                return next == PendingDistributionManifestStatus.WARMING;
            }
            case WARMING -> {
                switch (next) {
                    case READY -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == PendingDistributionManifestStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(PendingDistributionManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("pending distribution manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s [%s]", code, title);
    }

    public double measuredValue() {
        return amount;
    }

    public PendingDistributionManifest copy() {
        return new PendingDistributionManifest(
                code,
                title,
                locale,
                externalRef,
                unit,
                reviewer,
                contactEmail,
                amount,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
