package com.acme.finance.ops.closeopsimporter;

import com.acme.assets.v1.AssetTransferApprovalServiceGrpc;
import com.acme.assets.v1.GetAssetTransferApprovalStatusRequest;
import com.acme.common.v1.PageRequest;
import com.acme.finance.platform.ChannelRegistry;
import com.acme.forecasting.v1.CountDemandForecastsRequest;
import com.acme.forecasting.v1.DemandForecastQueryServiceGrpc;
import com.acme.lending.v1.LoanApplication;
import com.acme.lending.v1.LoanApplicationWorkflowServiceGrpc;
import com.acme.lending.v1.RetryLoanApplicationWorkflowRequest;
import com.acme.treasury.v1.CashPositionWorkflowServiceGrpc;
import com.acme.treasury.v1.RetryCashPositionWorkflowRequest;
import com.acme.workplaces.v1.Building;
import com.acme.workplaces.v1.BuildingCalculationServiceGrpc;
import com.acme.workplaces.v1.EstimateBuildingRequest;
import java.util.Map;

/** Reads acme.assets.v1.AssetTransferApprovalService/GetAssetTransferApprovalStatus and hands what it keeps to the sink of its kind. */
final class ForwardAssetTransferApprovalStatusNumber {
    private ForwardAssetTransferApprovalStatusNumber() {}

    /** What the job keeps of each GetAssetTransferApprovalStatus response. */
    record Snapshot(String number, String status) {}

    /** Where the job hands each row. */
    interface Sink {
        void send(Snapshot row);
    }

    /** Writes rows to acme.lending.v1.LoanApplicationWorkflowService. */
    static final class LoanApplicationWorkflowSink implements Sink {
        private final LoanApplicationWorkflowServiceGrpc.LoanApplicationWorkflowServiceBlockingStub stub;

        LoanApplicationWorkflowSink(ChannelRegistry channels) {
            this.stub = LoanApplicationWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.lending.v1.LoanApplicationWorkflowService"));
        }

        @Override
        public void send(Snapshot row) {
            stub.retryLoanApplicationWorkflow(RetryLoanApplicationWorkflowRequest.newBuilder()
                    .setLoanApplication(LoanApplication.newBuilder().setNumber(row.status()))
                    .setLoanApplicationId(row.number())
                    .build());
        }
    }

    /** Hands rows to acme.treasury.v1.CashPositionWorkflowService. */
    static final class CashPositionWorkflowSink implements Sink {
        private final CashPositionWorkflowServiceGrpc.CashPositionWorkflowServiceBlockingStub stub;

        CashPositionWorkflowSink(ChannelRegistry channels) {
            this.stub = CashPositionWorkflowServiceGrpc.newBlockingStub(channels.lookup("acme.treasury.v1.CashPositionWorkflowService"));
        }

        @Override
        public void send(Snapshot row) {
            stub.retryCashPositionWorkflow(RetryCashPositionWorkflowRequest.newBuilder()
                    .setDetails(RetryCashPositionWorkflowRequest.Details.newBuilder().setInitiatedBy(row.status()))
                    .build());
        }
    }

    /** Hands rows to acme.forecasting.v1.DemandForecastQueryService. */
    static final class DemandForecastQuerySink implements Sink {
        private final DemandForecastQueryServiceGrpc.DemandForecastQueryServiceBlockingStub stub;

        DemandForecastQuerySink(ChannelRegistry channels) {
            this.stub = DemandForecastQueryServiceGrpc.newBlockingStub(channels.lookup("acme.forecasting.v1.DemandForecastQueryService"));
        }

        @Override
        public void send(Snapshot row) {
            stub.countDemandForecasts(CountDemandForecastsRequest.newBuilder()
                    .setPage(PageRequest.newBuilder().setPageToken(row.status()))
                    .build());
        }
    }

    /** Hands rows to acme.workplaces.v1.BuildingCalculationService. */
    static final class BuildingCalculationSink implements Sink {
        private final BuildingCalculationServiceGrpc.BuildingCalculationServiceBlockingStub stub;

        BuildingCalculationSink(ChannelRegistry channels) {
            this.stub = BuildingCalculationServiceGrpc.newBlockingStub(channels.lookup("acme.workplaces.v1.BuildingCalculationService"));
        }

        @Override
        public void send(Snapshot row) {
            stub.estimateBuilding(EstimateBuildingRequest.newBuilder()
                    .setBuilding(Building.newBuilder().setParentId(row.number()))
                    .build());
        }
    }

    static void run(ChannelRegistry channels) {
        var reader = AssetTransferApprovalServiceGrpc.newBlockingStub(channels.lookup("acme.assets.v1.AssetTransferApprovalService"));
        var response = reader.getAssetTransferApprovalStatus(GetAssetTransferApprovalStatusRequest.newBuilder().setAssetTransferId("main-forward-asset-transfer-approval-status-number").build());
        Snapshot row = new Snapshot(response.getAssetTransfer().getNumber(), response.getResult().getStatus());
        Map<String, Sink> registry = Map.of(
                "loan-application-workflow", new LoanApplicationWorkflowSink(channels),
                "cash-position-workflow", new CashPositionWorkflowSink(channels),
                "demand-forecast-query", new DemandForecastQuerySink(channels),
                "building-calculation", new BuildingCalculationSink(channels));
        registry.get("building-calculation").send(row);
    }
}
