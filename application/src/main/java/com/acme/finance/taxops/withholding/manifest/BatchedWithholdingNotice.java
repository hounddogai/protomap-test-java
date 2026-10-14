package com.acme.finance.taxops.withholding.manifest;

import com.acme.finance.kit.text.Text;

/** A batched withholding notice as the withholding team keeps it. */
public final class BatchedWithholdingNotice {
    private final String code;
    private final String name;
    private final String glAccount;
    private final double ceiling;
    private final String externalRef;
    private final String source;
    private final double margin;
    private final String phone;
    private final double minimum;
    private final String entityCode;
    private BatchedWithholdingNoticeStatus status;

    public BatchedWithholdingNotice(
            String code,
            String name,
            String glAccount,
            double ceiling,
            String externalRef,
            String source,
            double margin,
            String phone,
            double minimum,
            String entityCode,
            BatchedWithholdingNoticeStatus status) {
        this.code = code;
        this.name = name;
        this.glAccount = glAccount;
        this.ceiling = ceiling;
        this.externalRef = externalRef;
        this.source = source;
        this.margin = margin;
        this.phone = phone;
        this.minimum = minimum;
        this.entityCode = entityCode;
        this.status = status;
    }

    public String getCode() {
        return code;
    }

    public String getName() {
        return name;
    }

    public String getGlAccount() {
        return glAccount;
    }

    public double getCeiling() {
        return ceiling;
    }

    public String getExternalRef() {
        return externalRef;
    }

    public String getSource() {
        return source;
    }

    public double getMargin() {
        return margin;
    }

    public String getPhone() {
        return phone;
    }

    public double getMinimum() {
        return minimum;
    }

    public String getEntityCode() {
        return entityCode;
    }

    public BatchedWithholdingNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(BatchedWithholdingNoticeStatus status) {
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

    public boolean canMoveTo(BatchedWithholdingNoticeStatus next) {
        switch (status) {
            case IDLE -> {
                switch (next) {
                    case DRAINING -> {
                        return true;
                    }
                }
                return false;
            }
            case WARMING -> {
                switch (next) {
                    case DRAINING, STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case READY -> {
                switch (next) {
                    case STOPPED -> {
                        return true;
                    }
                }
                return false;
            }
            case DRAINING -> {
                return next == BatchedWithholdingNoticeStatus.STOPPED;
            }
        }
        return false;
    }

    public void moveTo(BatchedWithholdingNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("batched withholding notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, name);
    }

    public double netLoad() {
        return Math.round((ceiling - minimum) * 100.0) / 100.0;
    }

    public BatchedWithholdingNotice copy() {
        return new BatchedWithholdingNotice(
                code,
                name,
                glAccount,
                ceiling,
                externalRef,
                source,
                margin,
                phone,
                minimum,
                entityCode,
                status);
    }

    public String groupKey() {
        return Text.normalize(source);
    }
}
