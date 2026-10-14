package com.acme.finance.investor.distribution.distributionmanifest;

import com.acme.finance.kit.text.Text;
import java.util.List;

/** A legacy distribution estimate. Its code is unique within a tenant. */
public final class LegacyDistributionEstimate {
    private String code;
    private String name;
    private final double score;
    private String contactEmail;
    private final String invoiceRef;
    private final String ownerId;
    private final String source;
    private final List<String> tags;
    private final String costCenter;
    private double weight;
    private LegacyDistributionEstimateStatus status;

    public LegacyDistributionEstimate(
            String code,
            String name,
            double score,
            String contactEmail,
            String invoiceRef,
            String ownerId,
            String source,
            List<String> tags,
            String costCenter,
            double weight,
            LegacyDistributionEstimateStatus status) {
        this.code = code;
        this.name = name;
        this.score = score;
        this.contactEmail = contactEmail;
        this.invoiceRef = invoiceRef;
        this.ownerId = ownerId;
        this.source = source;
        this.tags = tags;
        this.costCenter = costCenter;
        this.weight = weight;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public void setCode(String code) {
        this.code = code;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getScore() {
        return score;
    }

    public String getContactEmail() {
        return contactEmail;
    }

    public void setContactEmail(String contactEmail) {
        this.contactEmail = contactEmail;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public String getSource() {
        return source;
    }

    public List<String> getTags() {
        return tags;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getWeight() {
        return weight;
    }

    public void setWeight(double weight) {
        this.weight = weight;
    }

    public LegacyDistributionEstimateStatus getStatus() {
        return status;
    }

    public void setStatus(LegacyDistributionEstimateStatus status) {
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

    public boolean canMoveTo(LegacyDistributionEstimateStatus next) {
        switch (status) {
            case CREATED -> {
                return next == LegacyDistributionEstimateStatus.VALIDATED;
            }
            case VALIDATED -> {
                return next == LegacyDistributionEstimateStatus.RETIRED;
            }
            case PUBLISHED -> {
                return next == LegacyDistributionEstimateStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(LegacyDistributionEstimateStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("legacy distribution estimate %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "legacy distribution estimate", code);
    }

    public boolean hasTag(String tag) {
        for (String candidate : tags) {
            if (Text.normalize(candidate).equals(Text.normalize(tag))) {
                return true;
            }
        }
        return false;
    }

    public double adjustedExposure() {
        return Math.round(score * weight * 100.0) / 100.0;
    }

    public LegacyDistributionEstimate copy() {
        return new LegacyDistributionEstimate(
                code,
                name,
                score,
                contactEmail,
                invoiceRef,
                ownerId,
                source,
                tags,
                costCenter,
                weight,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
