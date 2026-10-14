package com.acme.finance.credit.limitbreach.batch;

import com.acme.finance.kit.text.Text;

/** A regional limit breach agreement as the limit breach team keeps it. */
public final class RegionalLimitBreachAgreement {
    private String code;
    private String title;
    private String country;
    private int createdAt;
    private final String reviewer;
    private final boolean archived;
    private final String region;
    private final int quantity;
    private final String channel;
    private final String checksum;
    private RegionalLimitBreachAgreementStatus status;

    public RegionalLimitBreachAgreement(
            String code,
            String title,
            String country,
            int createdAt,
            String reviewer,
            boolean archived,
            String region,
            int quantity,
            String channel,
            String checksum,
            RegionalLimitBreachAgreementStatus status) {
        this.code = code;
        this.title = title;
        this.country = country;
        this.createdAt = createdAt;
        this.reviewer = reviewer;
        this.archived = archived;
        this.region = region;
        this.quantity = quantity;
        this.channel = channel;
        this.checksum = checksum;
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

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public int getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(int createdAt) {
        this.createdAt = createdAt;
    }

    public String getReviewer() {
        return reviewer;
    }

    public boolean isArchived() {
        return archived;
    }

    public String getRegion() {
        return region;
    }

    public int getQuantity() {
        return quantity;
    }

    public String getChannel() {
        return channel;
    }

    public String getChecksum() {
        return checksum;
    }

    public RegionalLimitBreachAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(RegionalLimitBreachAgreementStatus status) {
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

    public boolean canMoveTo(RegionalLimitBreachAgreementStatus next) {
        switch (status) {
            case PLANNED -> {
                switch (next) {
                    case IN_PROGRESS, COMPLETED -> {
                        return true;
                    }
                }
                return false;
            }
            case SCHEDULED -> {
                switch (next) {
                    case CANCELLED -> {
                        return true;
                    }
                }
                return false;
            }
            case IN_PROGRESS -> {
                return next == RegionalLimitBreachAgreementStatus.COMPLETED || next == RegionalLimitBreachAgreementStatus.CANCELLED;
            }
            case COMPLETED -> {
                return next == RegionalLimitBreachAgreementStatus.CANCELLED;
            }
        }
        return false;
    }

    public void moveTo(RegionalLimitBreachAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("regional limit breach agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.createdAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double weightedExposure() {
        return Math.round(((double) createdAt + (double) quantity) * 100.0) / 100.0;
    }

    public RegionalLimitBreachAgreement copy() {
        return new RegionalLimitBreachAgreement(
                code,
                title,
                country,
                createdAt,
                reviewer,
                archived,
                region,
                quantity,
                channel,
                checksum,
                status);
    }

    public String groupKey() {
        return Text.normalize(country);
    }
}
