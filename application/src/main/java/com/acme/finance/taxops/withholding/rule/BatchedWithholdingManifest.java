package com.acme.finance.taxops.withholding.rule;

import com.acme.finance.kit.text.Text;

/** A batched withholding manifest. Its code is unique within a tenant. */
public final class BatchedWithholdingManifest {
    private final String code;
    private final String title;
    private final int durationMinutes;
    private final double discount;
    private final double principal;
    private final int limit;
    private BatchedWithholdingManifestStatus status;

    public BatchedWithholdingManifest(
            String code,
            String title,
            int durationMinutes,
            double discount,
            double principal,
            int limit,
            BatchedWithholdingManifestStatus status) {
        this.code = code;
        this.title = title;
        this.durationMinutes = durationMinutes;
        this.discount = discount;
        this.principal = principal;
        this.limit = limit;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getTitle() {
        return title;
    }

    public int getDurationMinutes() {
        return durationMinutes;
    }

    public double getDiscount() {
        return discount;
    }

    public double getPrincipal() {
        return principal;
    }

    public int getLimit() {
        return limit;
    }

    public BatchedWithholdingManifestStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedWithholdingManifestStatus status) {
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

    public boolean canMoveTo(BatchedWithholdingManifestStatus next) {
        switch (status) {
            case PROPOSED -> {
                return next == BatchedWithholdingManifestStatus.APPROVED || next == BatchedWithholdingManifestStatus.WITHDRAWN;
            }
            case APPROVED -> {
                return next == BatchedWithholdingManifestStatus.WITHDRAWN;
            }
            case REJECTED -> {
                switch (next) {
                    case WITHDRAWN -> {
                        return true;
                    }
                }
                return false;
            }
        }
        return false;
    }

    public void moveTo(BatchedWithholdingManifestStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched withholding manifest %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s %s", "batched withholding manifest", code);
    }

    public double effectiveValue() {
        return Math.round(principal * (double) durationMinutes * 100.0) / 100.0;
    }

    public BatchedWithholdingManifest copy() {
        return new BatchedWithholdingManifest(code, title, durationMinutes, discount, principal, limit, status);
    }

    public String groupKey() {
        return Text.normalize(title);
    }
}
