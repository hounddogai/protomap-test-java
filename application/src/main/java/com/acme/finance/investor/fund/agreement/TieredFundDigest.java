package com.acme.finance.investor.fund.agreement;

import com.acme.finance.kit.text.Text;

/** One tiered fund digest, with what the planners need to act on it. */
public final class TieredFundDigest {
    private String code;
    private String name;
    private double exposure;
    private String description;
    private double approvalLimit;
    private int version;
    private final int graceDays;
    private final String invoiceRef;
    private final int limit;
    private final String ownerId;
    private TieredFundDigestStatus status;

    public TieredFundDigest(
            String code,
            String name,
            double exposure,
            String description,
            double approvalLimit,
            int version,
            int graceDays,
            String invoiceRef,
            int limit,
            String ownerId,
            TieredFundDigestStatus status) {
        this.code = code;
        this.name = name;
        this.exposure = exposure;
        this.description = description;
        this.approvalLimit = approvalLimit;
        this.version = version;
        this.graceDays = graceDays;
        this.invoiceRef = invoiceRef;
        this.limit = limit;
        this.ownerId = ownerId;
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

    public double getExposure() {
        return exposure;
    }

    public void setExposure(double exposure) {
        this.exposure = exposure;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public double getApprovalLimit() {
        return approvalLimit;
    }

    public void setApprovalLimit(double approvalLimit) {
        this.approvalLimit = approvalLimit;
    }

    public int getVersion() {
        return version;
    }

    public void setVersion(int version) {
        this.version = version;
    }

    public int getGraceDays() {
        return graceDays;
    }

    public String getInvoiceRef() {
        return invoiceRef;
    }

    public int getLimit() {
        return limit;
    }

    public String getOwnerId() {
        return ownerId;
    }

    public TieredFundDigestStatus getStatus() {
        return status;
    }

    public void setStatus(TieredFundDigestStatus status) {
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

    public boolean canMoveTo(TieredFundDigestStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == TieredFundDigestStatus.APPROVED || next == TieredFundDigestStatus.REJECTED;
            }
            case APPROVED -> {
                switch (next) {
                    case REJECTED, WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
            case REJECTED -> {
                return next == TieredFundDigestStatus.WITHDRAWN;
            }
        }
        return false;
    }

    public void moveTo(TieredFundDigestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("tiered fund digest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
        this.version += 1;
    }

    public String label() {
        return String.format("%s %s", "tiered fund digest", code);
    }

    public double netExposure() {
        return Math.round((double) graceDays * approvalLimit * 100.0) / 100.0;
    }

    public TieredFundDigest copy() {
        return new TieredFundDigest(
                code,
                name,
                exposure,
                description,
                approvalLimit,
                version,
                graceDays,
                invoiceRef,
                limit,
                ownerId,
                status);
    }

    public String groupKey() {
        return Text.normalize(name);
    }
}
