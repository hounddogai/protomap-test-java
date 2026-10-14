package com.acme.finance.fpna.planversion.versionallocation;

import com.acme.finance.kit.text.Text;
import java.util.Map;

/** A tiered plan version notice. Its code is unique within a tenant. */
public final class TieredPlanVersionNotice {
    private final String code;
    private String title;
    private final int batchSize;
    private final Map<String, String> attributes;
    private final String costCenter;
    private int expiresAt;
    private double approvalLimit;
    private String checksum;
    private final String summary;
    private final double maximum;
    private final String unit;
    private TieredPlanVersionNoticeStatus status;

    public TieredPlanVersionNotice(
            String code,
            String title,
            int batchSize,
            Map<String, String> attributes,
            String costCenter,
            int expiresAt,
            double approvalLimit,
            String checksum,
            String summary,
            double maximum,
            String unit,
            TieredPlanVersionNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.batchSize = batchSize;
        this.attributes = attributes;
        this.costCenter = costCenter;
        this.expiresAt = expiresAt;
        this.approvalLimit = approvalLimit;
        this.checksum = checksum;
        this.summary = summary;
        this.maximum = maximum;
        this.unit = unit;
        this.status = status;
    }

    public String getCode() {
        return code;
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

    public Map<String, String> getAttributes() {
        return attributes;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public int getExpiresAt() {
        return expiresAt;
    }

    public void setExpiresAt(int expiresAt) {
        this.expiresAt = expiresAt;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public String getChecksum() {
        return checksum;
    }

    public void setChecksum(String checksum) {
        this.checksum = checksum;
    }

    public String getSummary() {
        return summary;
    }

    public double getMaximum() {
        return maximum;
    }

    public String getUnit() {
        return unit;
    }

    public TieredPlanVersionNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(TieredPlanVersionNoticeStatus status) {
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

    public boolean canMoveTo(TieredPlanVersionNoticeStatus next) {
        switch (status) {
            case NEW -> {
                switch (next) {
                    case QUEUED, DONE -> {
                        return true;
                    }
                }
                return false;
            }
            case QUEUED -> {
                return next == TieredPlanVersionNoticeStatus.FAILED;
            }
            case RUNNING -> {
                return next == TieredPlanVersionNoticeStatus.DONE;
            }
            case DONE -> {
                return next == TieredPlanVersionNoticeStatus.FAILED;
            }
        }
        return false;
    }

    public void moveTo(TieredPlanVersionNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered plan version notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.expiresAt = (int) (System.currentTimeMillis() / 1000L);
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public String attribute(String key, String fallback) {
        String found = attributes.get(key);
        if (found == null) {
            return fallback;
        }
        if ("".equals(found.strip())) {
            return fallback;
        }
        return found;
    }

    public double projectedValue() {
        return Math.round(((double) expiresAt - maximum) * 100.0) / 100.0;
    }

    public TieredPlanVersionNotice copy() {
        return new TieredPlanVersionNotice(
                code,
                title,
                batchSize,
                attributes,
                costCenter,
                expiresAt,
                approvalLimit,
                checksum,
                summary,
                maximum,
                unit,
                status);
    }

    public String groupKey() {
        return Text.normalize(unit);
    }
}
