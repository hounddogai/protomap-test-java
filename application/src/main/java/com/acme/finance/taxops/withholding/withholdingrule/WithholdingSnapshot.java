package com.acme.finance.taxops.withholding.withholdingrule;

import com.acme.finance.kit.text.Text;

/** A withholding snapshot. Its code is unique within a tenant. */
public final class WithholdingSnapshot {
    private String code;
    private final String title;
    private int version;
    private double ratio;
    private String reviewer;
    private final String fiscalPeriod;
    private final String locale;
    private final String costCenter;
    private final double approvalLimit;
    private double principal;
    private final int batchSize;
    private WithholdingSnapshotStatus status;

    public WithholdingSnapshot(
            String code,
            String title,
            int version,
            double ratio,
            String reviewer,
            String fiscalPeriod,
            String locale,
            String costCenter,
            double approvalLimit,
            double principal,
            int batchSize,
            WithholdingSnapshotStatus status) {
        this.code = code;
        this.title = title;
        this.version = version;
        this.ratio = ratio;
        this.reviewer = reviewer;
        this.fiscalPeriod = fiscalPeriod;
        this.locale = locale;
        this.costCenter = costCenter;
        this.approvalLimit = approvalLimit;
        this.principal = principal;
        this.batchSize = batchSize;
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

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public double getRatio() {
        return ratio;
    }

    public void setRatio(double ratio) {
        this.ratio = ratio;
    }

    public String getReviewer() {
        return reviewer;
    }

    public void setReviewer(String reviewer) {
        this.reviewer = reviewer;
    }

    public String getFiscalPeriod() {
        return fiscalPeriod;
    }

    public String getLocale() {
        return locale;
    }

    public String getCostCenter() {
        return costCenter;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public double getPrincipal() {
        return principal;
    }

    public void setPrincipal(double principal) {
        this.principal = principal;
    }

    public int getBatchSize() {
        return batchSize;
    }

    public WithholdingSnapshotStatus getStatus() {
        return status;
    }

    public void setStatus(WithholdingSnapshotStatus status) {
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

    public boolean canMoveTo(WithholdingSnapshotStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case PUBLISHED, RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == WithholdingSnapshotStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(WithholdingSnapshotStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("withholding snapshot %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s / %s", code, title);
    }

    public double netTotal() {
        return Math.round((ratio + approvalLimit) * 100.0) / 100.0;
    }

    public WithholdingSnapshot copy() {
        return new WithholdingSnapshot(
                code,
                title,
                version,
                ratio,
                reviewer,
                fiscalPeriod,
                locale,
                costCenter,
                approvalLimit,
                principal,
                batchSize,
                status);
    }

    public String groupKey() {
        return Text.normalize(locale);
    }
}
