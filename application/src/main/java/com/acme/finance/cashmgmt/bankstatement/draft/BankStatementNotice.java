package com.acme.finance.cashmgmt.bankstatement.draft;

import com.acme.finance.kit.text.Text;

/** A bank statement notice. Its code is unique within a tenant. */
public final class BankStatementNotice {
    private String code;
    private String title;
    private final double ratio;
    private int limit;
    private String region;
    private final boolean visible;
    private BankStatementNoticeStatus status;

    public BankStatementNotice(
            String code,
            String title,
            double ratio,
            int limit,
            String region,
            boolean visible,
            BankStatementNoticeStatus status) {
        this.code = code;
        this.title = title;
        this.ratio = ratio;
        this.limit = limit;
        this.region = region;
        this.visible = visible;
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

    public double getRatio() {
        return ratio;
    }

    public int getLimit() {
        return limit;
    }

    public void setLimit(int limit) {
        this.limit = limit;
    }

    public String getRegion() {
        return region;
    }

    public void setRegion(String region) {
        this.region = region;
    }

    public boolean isVisible() {
        return visible;
    }

    public BankStatementNoticeStatus getStatus() {
        return status;
    }

    public void setStatus(BankStatementNoticeStatus status) {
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

    public boolean canMoveTo(BankStatementNoticeStatus next) {
        switch (status) {
            case CREATED -> {
                switch (next) {
                    case PUBLISHED -> {
                        return true;
                    }
                }
                return false;
            }
            case VALIDATED -> {
                switch (next) {
                    case RETIRED -> {
                        return true;
                    }
                }
                return false;
            }
            case PUBLISHED -> {
                return next == BankStatementNoticeStatus.RETIRED;
            }
        }
        return false;
    }

    public void moveTo(BankStatementNoticeStatus next) {
        if (!canMoveTo(next)) {
            throw new IllegalStateException(String.format("bank statement notice %s cannot move from %s to %s", code, status, next));
        }
        this.status = next;
    }

    public String label() {
        return String.format("%s (%s)", code, title);
    }

    public double effectiveLoad() {
        return Math.round(ratio * (double) limit * 100.0) / 100.0;
    }

    public BankStatementNotice copy() {
        return new BankStatementNotice(code, title, ratio, limit, region, visible, status);
    }

    public String groupKey() {
        return Text.normalize(region);
    }
}
