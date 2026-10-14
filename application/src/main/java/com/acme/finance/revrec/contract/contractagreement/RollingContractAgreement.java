package com.acme.finance.revrec.contract.contractagreement;

import com.acme.finance.kit.text.Text;

/** One rolling contract agreement, with what the planners need to act on it. */
public final class RollingContractAgreement {
    private String code;
    private String label;
    private int updatedAt;
    private String title;
    private final int batchSize;
    private final double discount;
    private String description;
    private final String segment;
    private RollingContractAgreementStatus status;

    public RollingContractAgreement(
            String code,
            String label,
            int updatedAt,
            String title,
            int batchSize,
            double discount,
            String description,
            String segment,
            RollingContractAgreementStatus status) {
        this.code = code;
        this.label = label;
        this.updatedAt = updatedAt;
        this.title = title;
        this.batchSize = batchSize;
        this.discount = discount;
        this.description = description;
        this.segment = segment;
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

    public void setLabel(String label) {
        this.label = label;
    }

    public int getUpdatedAt() {
        return updatedAt;
    }

    public void setUpdatedAt(int updatedAt) {
        this.updatedAt = updatedAt;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public double getDiscount() {
        return discount;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getSegment() {
        return segment;
    }

    public RollingContractAgreementStatus getStatus() {
        return status;
    }

    public void setStatus(RollingContractAgreementStatus status) {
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

    public boolean canMoveTo(RollingContractAgreementStatus next) {
        switch (status) {
            case CREATED -> {
                return next == RollingContractAgreementStatus.VALIDATED || next == RollingContractAgreementStatus.RETIRED;
            }
            case VALIDATED -> {
                return next == RollingContractAgreementStatus.PUBLISHED || next == RollingContractAgreementStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == RollingContractAgreementStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(RollingContractAgreementStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("rolling contract agreement %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.updatedAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String displayLabel() {
        return String.format("%s (%s)", code, label);
    }

    public double netVolume() {
        return Math.round((double) updatedAt * (double) batchSize * 100.0) / 100.0;
    }

    public RollingContractAgreement copy() {
        return new RollingContractAgreement(
                code,
                label,
                updatedAt,
                title,
                batchSize,
                discount,
                description,
                segment,
                status);
    }

    public String groupKey() {
        return Text.normalize(segment);
    }
}
